namespace PanoramaPlagins.Common
{
    partial class TockenDialog
    {
        /// <summary>
        /// Required designer variable.
        /// </summary>
        private System.ComponentModel.IContainer components = null;

        /// <summary>
        /// Clean up any resources being used.
        /// </summary>
        /// <param name="disposing">true if managed resources should be disposed; otherwise, false.</param>
        protected override void Dispose(bool disposing)
        {
            if (disposing && (components != null))
            {
                components.Dispose();
            }
            base.Dispose(disposing);
        }

        #region Windows Form Designer generated code

        /// <summary>
        /// Required method for Designer support - do not modify
        /// the contents of this method with the code editor.
        /// </summary>
        private void InitializeComponent()
        {
            System.ComponentModel.ComponentResourceManager resources = new System.ComponentModel.ComponentResourceManager(typeof(TockenDialog));
            this.label1 = new System.Windows.Forms.Label();
            this.tbPIN = new System.Windows.Forms.TextBox();
            this.tbTockencode = new System.Windows.Forms.TextBox();
            this.label2 = new System.Windows.Forms.Label();
            this.bOK = new System.Windows.Forms.Button();
            this.SuspendLayout();
            // 
            // label1
            // 
            this.label1.AutoSize = true;
            this.label1.Location = new System.Drawing.Point(92, 32);
            this.label1.Name = "label1";
            this.label1.Size = new System.Drawing.Size(28, 13);
            this.label1.TabIndex = 0;
            this.label1.Text = "PIN:";
            this.label1.TextAlign = System.Drawing.ContentAlignment.TopRight;
            // 
            // tbPIN
            // 
            this.tbPIN.Location = new System.Drawing.Point(126, 29);
            this.tbPIN.Name = "tbPIN";
            this.tbPIN.Size = new System.Drawing.Size(176, 20);
            this.tbPIN.TabIndex = 1;
            // 
            // tbTockencode
            // 
            this.tbTockencode.Location = new System.Drawing.Point(126, 71);
            this.tbTockencode.Name = "tbTockencode";
            this.tbTockencode.Size = new System.Drawing.Size(176, 20);
            this.tbTockencode.TabIndex = 3;
            // 
            // label2
            // 
            this.label2.AutoSize = true;
            this.label2.Location = new System.Drawing.Point(49, 74);
            this.label2.Name = "label2";
            this.label2.Size = new System.Drawing.Size(71, 13);
            this.label2.TabIndex = 2;
            this.label2.Text = "Tockencode:";
            this.label2.TextAlign = System.Drawing.ContentAlignment.TopRight;
            // 
            // bOK
            // 
            this.bOK.Location = new System.Drawing.Point(268, 115);
            this.bOK.Name = "bOK";
            this.bOK.Size = new System.Drawing.Size(54, 23);
            this.bOK.TabIndex = 4;
            this.bOK.Text = "OK";
            this.bOK.UseVisualStyleBackColor = true;
            this.bOK.Click += new System.EventHandler(this.bOK_Click);
            // 
            // TockenDialog
            // 
            this.AutoScaleDimensions = new System.Drawing.SizeF(6F, 13F);
            this.AutoScaleMode = System.Windows.Forms.AutoScaleMode.Font;
            this.ClientSize = new System.Drawing.Size(337, 150);
            this.Controls.Add(this.bOK);
            this.Controls.Add(this.tbTockencode);
            this.Controls.Add(this.label2);
            this.Controls.Add(this.tbPIN);
            this.Controls.Add(this.label1);
            this.FormBorderStyle = System.Windows.Forms.FormBorderStyle.FixedDialog;
            this.Icon = ((System.Drawing.Icon)(resources.GetObject("$this.Icon")));
            this.MaximizeBox = false;
            this.MinimizeBox = false;
            this.Name = "TockenDialog";
            this.Text = "Tocken Dialog";
            this.ResumeLayout(false);
            this.PerformLayout();

        }

        #endregion

        private System.Windows.Forms.Label label1;
        private System.Windows.Forms.TextBox tbPIN;
        private System.Windows.Forms.TextBox tbTockencode;
        private System.Windows.Forms.Label label2;
        private System.Windows.Forms.Button bOK;
    }
}