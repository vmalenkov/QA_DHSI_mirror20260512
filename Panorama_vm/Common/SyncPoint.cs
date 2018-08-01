using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading;

namespace Panorama_vm.Common
{
    class SyncPoint
    {
        private object m_syncPointLock = new object();
        private int m_syncPointUserCount;
        private int m_waiterCount;
        private ManualResetEvent m_syncPointEvent = new ManualResetEvent(false);

        // Constructor
        // The syncPointUserCount argument specifies the number of calling threads
        // that must call the Wait() method before the Wait() method will return
        // (except in the case of a timeout)
        public SyncPoint(int syncPointUserCount)
        {
            m_syncPointUserCount = syncPointUserCount;
        }

        // Wait for syncPointUserCount number of threads to reach this point,
        // but timeout after the specified number of milliseconds
        public void Wait(int timeoutInMilliseconds, bool throwExceptionOnTimeout)
        {
            Monitor.Enter(m_syncPointLock);
            ++m_waiterCount;
            if (m_waiterCount < m_syncPointUserCount)
            {
                Monitor.Exit(m_syncPointLock);
                if (!m_syncPointEvent.WaitOne(timeoutInMilliseconds, false) && throwExceptionOnTimeout)
                {
                    m_syncPointEvent.Set();
                    throw new ApplicationException("Timed out waiting for sync point");
                }
            }
            else
            {
                m_syncPointEvent.Set();
                m_waiterCount = 0;
                m_syncPointEvent = new ManualResetEvent(false);
                Monitor.Exit(m_syncPointLock);
            }
        }
    }
}
