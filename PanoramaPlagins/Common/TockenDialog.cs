using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using System.Windows.Forms;

namespace PanoramaPlagins.Common
{
    public partial class TockenDialog : Form
    {
        string _PIN = "";
        public string PIN
        {
            get
            {
                return _PIN;
            }

        }

        string _Tockencode = "";
        public string Tockencode
        {
            get
            {
                return _Tockencode;
            }

        } 
 
        public TockenDialog()
        {
            InitializeComponent();
        }

        public TockenDialog(string user)
        {
            InitializeComponent();

            this.Text = user + " - " + this.Text;
        }

        private void bOK_Click(object sender, EventArgs e)
        {
            _PIN = this.tbPIN.Text;
            _Tockencode = this.tbTockencode.Text;

            this.DialogResult = DialogResult.OK;
        }

        private void button1_Click(object sender, EventArgs e)
        {
            this.DialogResult = DialogResult.Cancel;
        }

    }
}
