using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace Panorama_vm.PHDP.Common
{
    public class Test
    {
        static void Main(string[] args)
        {
            ActionsIHRREST action = new ActionsIHRREST();
            //action.GetPatient(null, null);
            //action.TestDownloadClinicsIHR(null, null);
            // Display the number of command line arguments:

            string decompressPath = "C:/TEMP/ZipTest/TestCShrp";
            string jsonFile = "clinic_100510.ihr";
            action.ExtractJsonValues("C:/01.MOH/05.DM/ExtractMap.xlsx", "Clinic", decompressPath + "/" + jsonFile);

            Console.WriteLine("Operation completed. Enter any key to close app!");
            string response = Console.ReadLine();
            
        }
    }
}
