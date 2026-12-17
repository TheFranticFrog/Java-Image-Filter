import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class ImageFilter {
    //main
    public static void main(String[] args){
        System.out.println("Java Image Viewer Filter");

        String inputFileName = "original.jpg";

        try{
            //load
            System.out.println("Loading Image: "+inputFileName);
            BufferedImage originalImage = ImageIO.read(new File(inputFileName));


            //check if its valid
            if (originalImage==null){
                System.out.println("The image could not be loaded :(");
                return;
            }

            //report load
            System.out.println("Image presumably loaded correctly!");
            System.out.println();

            //run grayscale
            System.out.println("Running grayscale filter...");
            BufferedImage grayscaleImage = createGrauscaleImage(originalImage);
            saveImage(grayscaleImage, "grayscale.png");

            //run inverted
            System.out.println("Running inversion filter...");
            BufferedImage invertedImage = createInvertedImage(originalImage);
            saveImage(invertedImage, "inverted.png");

            //run brighteningg
            System.out.println("Running brighten filter...");
            BufferedImage brightenImage = createBrightenedImage(originalImage, 100);
            saveImage(brightenImage, "brighten.png");

            //run darkening
            System.out.println("Running darken filter...");
            BufferedImage darkenedImage = createDarkenedImage(originalImage, 100);
            saveImage(darkenedImage, "darkened.png");

        }catch (IOException e){
            System.out.println("Error: "+e.getMessage());
        }
    }

    //method for grayscale
    public static BufferedImage createGrauscaleImage(BufferedImage originalImage){
        int width = originalImage.getWidth();
        int height = originalImage.getHeight();

        //create a new buffered image
        BufferedImage newImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

        //iterate over all pixels and change them
        for (int y = 0; y < height; y++){
            for (int x = 0; x < width; x++){
                Color originalColor = new Color(originalImage.getRGB(x, y));

                //break colors down to rgb
                int red = originalColor.getRed();
                int green = originalColor.getGreen();
                int blue = originalColor.getBlue();

                //get averrage
                int average = (red+green+blue)/3;
                Color grayscaleColor = new Color(average, average, average);
                newImage.setRGB(x, y, grayscaleColor.getRGB());
            }
        }

        //return img
        return newImage;
    }

    //method for inversion
    public static BufferedImage createInvertedImage(BufferedImage originalImage){
        //get width and height
        int width = originalImage.getWidth();
        int height = originalImage.getHeight();

        //create a new buffered image
        BufferedImage newImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

        //iterate over pixels
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                //get color of current pixel
                Color originalColor = new Color(originalImage.getRGB(x, y));

                //invert color
                int red=255-originalColor.getRed();
                int green=255-originalColor.getGreen();
                int blue=255-originalColor.getBlue();

                //paint pixel
                Color invertedColor = new Color(red, green, blue);
                newImage.setRGB(x, y, invertedColor.getRGB());
            }
        }

        //return img
        return newImage;
    }

    //method for brightening
    public static BufferedImage createBrightenedImage(BufferedImage originalImage, int amount){
        //get width and height
        int width = originalImage.getWidth();
        int height = originalImage.getHeight();

        //create a new buffered image
        BufferedImage newImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

        //iterate over pixels
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                //get color of current pixel
                Color originalColor = new Color(originalImage.getRGB(x, y));

                //brighten
                int red = keepInRange(originalColor.getRed()+amount);
                int green = keepInRange(originalColor.getGreen()+amount);
                int blue = keepInRange(originalColor.getBlue()+amount);
                //paint pixel
                Color brightenedColor = new Color(red, green, blue);
                newImage.setRGB(x, y, brightenedColor.getRGB());
            }
        }

        //return img
        return newImage;
    }

    //method for brightening
    public static BufferedImage createDarkenedImage(BufferedImage originalImage, int amount){
        //get width and height
        int width = originalImage.getWidth();
        int height = originalImage.getHeight();

        //create a new buffered image
        BufferedImage newImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

        //iterate over pixels
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                //get color of current pixel
                Color originalColor = new Color(originalImage.getRGB(x, y));

                //darken
                int red = keepInRange(originalColor.getRed()-amount);
                int green = keepInRange(originalColor.getGreen()-amount);
                int blue = keepInRange(originalColor.getBlue()-amount);
                //paint pixel
                Color darkenedColor = new Color(red, green, blue);
                newImage.setRGB(x, y, darkenedColor.getRGB());
            }
        }

        //return img
        return newImage;
    }

    //helper for saving image
    public static void saveImage(BufferedImage image, String fileName) throws IOException{
        //create file
        File outputFile = new File(fileName);
        //write file
        ImageIO.write(image, "png", outputFile);
        //confirm for user
        System.out.println("Saved "+fileName);
        System.out.println();
    }

    //helper for keeping rgb vals in range
    public static int keepInRange(int value){
        if (value<0)
            return 0;
        else if (value > 255)
            return 255;
        else
            return value;
    }
}
