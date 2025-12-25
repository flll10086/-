package tools;


import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import javax.imageio.stream.FileImageInputStream;
import javax.imageio.stream.ImageInputStream;
import javax.sound.sampled.*;
import java.awt.image.BufferedImage;
import java.awt.image.ColorModel;
import java.awt.image.IndexColorModel;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

//这个类中放一些加载的工具方法实现
public class Load {

    //加载图片方法
    public static BufferedImage loadImage(String path) {
        if (path == null) {
            System.err.println("Error: Image path is null.");
            return null;
        }
        URL resource = Load.class.getResource(path);
        if (resource == null) {
            System.err.println("Error: Image resource not found at path: " + path);
            return null;
        }
        try {
            return ImageIO.read(resource);
        } catch (IOException e) {
            System.err.println("Error: Failed to read image from path: " + path);
            e.printStackTrace();
            return null;
        }
    }

    /*
     *将 GIF 图分解为一帧一帧的图片并返回图片集合
     *@param gifFilePath GIF 文件的路径
     * @return 包含每一帧图片的集合
     * @throws IOException 处理 GIF 文件时可能出现的 IO 异常
     */
     //输入gif图的文件路径，返回图片集和
    public static List<BufferedImage> changeGifToImg(String gifFilePath)  {
        try  {
            List<BufferedImage> frames = new ArrayList<>();

            // 打开 GIF 文件
            ImageInputStream imageInputStream = new FileImageInputStream(new File(gifFilePath));

            // 获取 GIF 图像读取器
            ImageReader reader = ImageIO.getImageReadersByFormatName("gif").next();
            reader.setInput(imageInputStream);

            // 获取帧数
            int numFrames = reader.getNumImages(true);

            // 遍历每一帧
            for (int i = 0; i < numFrames; i++) {
                // 读取当前帧
                BufferedImage frame = reader.read(i);
                frames.add(frame);
            }

            // 关闭输入流
            imageInputStream.close();

            return frames;
        } catch (Exception e) {
            System.out.println("Error: Failed to load GIF file.");
            e.printStackTrace();
            return null;
        }
    }


    //将gif图翻转返回图片集
    public static List<BufferedImage> changeGifToImgConverter(String gifFilePath)  {
        try  {
            List<BufferedImage> frames = new ArrayList<>();

            // 打开 GIF 文件
            ImageInputStream imageInputStream = new FileImageInputStream(new File(gifFilePath));

            // 获取 GIF 图像读取器
            ImageReader reader = ImageIO.getImageReadersByFormatName("gif").next();
            reader.setInput(imageInputStream);

            // 获取帧数
            int numFrames = reader.getNumImages(true);

            // 遍历每一帧
            for (int i = 0; i < numFrames; i++) {
                // 读取当前帧
                BufferedImage frame = reader.read(i);
                frame = flipImageHorizontally(frame);
                frames.add(frame);
            }

            // 关闭输入流
            imageInputStream.close();

            return frames;
        } catch (Exception e) {
            System.out.println("Error: Failed to load GIF file.");
            e.printStackTrace();
            return null;
        }
    }

    // 将图片水平翻转
    // 将图片水平翻转
    public static BufferedImage flipImageHorizontally(BufferedImage image) {
        int width = image.getWidth();
        int height = image.getHeight();

        // 处理索引颜色模式
        ColorModel cm = image.getColorModel();
        if (cm instanceof IndexColorModel) {
            IndexColorModel icm = (IndexColorModel) cm;
            int size = icm.getMapSize();
            byte[] r = new byte[size];
            byte[] g = new byte[size];
            byte[] b = new byte[size];
            byte[] a = new byte[size];
            icm.getReds(r);
            icm.getGreens(g);
            icm.getBlues(b);
            icm.getAlphas(a);
            IndexColorModel newIcm = new IndexColorModel(icm.getPixelSize(), size, r, g, b, a);
            BufferedImage flippedImage = new BufferedImage(width, height, BufferedImage.TYPE_BYTE_INDEXED, newIcm);
            for (int y = 0; y < height; y++) {
                for (int x = 0; x < width; x++) {
                    flippedImage.setRGB(width - 1 - x, y, image.getRGB(x, y));
                }
            }
            return flippedImage;
        }

        // 非索引颜色模式
        BufferedImage flippedImage = new BufferedImage(width, height, image.getType());
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                flippedImage.setRGB(width - 1 - x, y, image.getRGB(x, y));
            }
        }
        return flippedImage;
    }



    //输入音频文件路径，载入音频文件并播放
    public void loadAudio(String path) {
        File file = new File(path);
        try {
            // 获取音频输入流
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(file);
            // 获取音频格式
            AudioFormat format = audioStream.getFormat();
            // 数据行信息对象，用于描述音频数据的参数
            DataLine.Info info = new DataLine.Info(Clip.class, format);
            // 检查系统是否支持该数据行
            if (!AudioSystem.isLineSupported(info)) {
                System.out.println("不支持该音频格式");
                return;
            }
            // 获取一个 Clip 对象，用于播放音频
            Clip audioClip = (Clip) AudioSystem.getLine(info);
            // 打开音频流
            audioClip.open(audioStream);
            // 开始播放音频
            audioClip.start();
            // 让程序等待音频播放完成
            // Thread.sleep(audioClip.getMicrosecondLength() / 1000);
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
        }
    }
}
