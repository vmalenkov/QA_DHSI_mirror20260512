package utility;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.graphics.PDXObject;
import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
 
import java.awt.image.BufferedImage;
import java.awt.image.RenderedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.imageio.ImageIO;
public class SaveImagesInPdf extends PDFStreamEngine {
	
	 public SaveImagesInPdf() throws IOException
	    {
	    }
	    public String logoPresent = null;
	    public int imageNumber = 1;
	    public List<RenderedImage> imageList = null;
	    public void getImage( PDDocument doc ) throws IOException
	    {
	        PDDocument document = doc;
	        //String fileName = "C:\\Users\\kapadiaam\\Downloads\\output(20).pdf";
	        try
	        {
	            //document = PDDocument.load( new File(fileName) );
	            
	            int pageNum = 0;
	            for( PDPage page : document.getPages() )
	            {
	                pageNum++;
	                PDResources resources = page.getResources();
	                //System.out.println( "Processing page: " + pageNum );
	                imageList = getImagesFromResources(resources);
	                int numberOfImages = imageList.size();
	                if(!imageList.equals(null))
	                {
	                //	for(int i=0; i < numberOfImages; i++)
	                //	{
	 	            //    ImageIO.write(imageList.get(i),"PNG",new File("C:\\Users\\kapadiaam\\Downloads\\image_"+imageNumber+".png"));
	                //	}
	 	            //    System.out.println("Logo present");
	 	                logoPresent = "Logo present";
	 	                imageNumber++;
	                }
	            }
	             
	        }
	        finally
	        {
	            if( document != null )
	            {
	                document.close();
	            }
	        }
	        
	    }
	    public List<RenderedImage> getImagesFromPDF(PDDocument document) throws IOException {
	        List<RenderedImage> images = new ArrayList<>();
	    for (PDPage page : document.getPages()) {
	        images.addAll(getImagesFromResources(page.getResources()));
	    }

	    return images;
	}

	private List<RenderedImage> getImagesFromResources(PDResources resources) throws IOException {
	    List<RenderedImage> images = new ArrayList<>();

	    for (COSName xObjectName : resources.getXObjectNames()) {
	        PDXObject xObject = resources.getXObject(xObjectName);

	        if (xObject instanceof PDFormXObject) {
	            images.addAll(getImagesFromResources(((PDFormXObject) xObject).getResources()));
	        } else if (xObject instanceof PDImageXObject) {
	            images.add(((PDImageXObject) xObject).getImage());
	        }
	    }

	    return images;
	}

}
