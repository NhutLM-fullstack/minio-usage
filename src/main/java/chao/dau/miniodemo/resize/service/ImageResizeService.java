package chao.dau.miniodemo.resize.service;

import org.springframework.stereotype.Service;

import net.coobird.thumbnailator.Thumbnails;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

@Service
public class ImageResizeService {

    // Resize về kích thước cụ thể (VD: thumbnail)
    public byte[] resize(MultipartFile file, int width, int height) throws IOException {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

        Thumbnails.of(file.getInputStream())
                .size(width, height)
                .outputFormat("jpg") // convert luôn sang jpg cho nhẹ
                .outputQuality(0.8)  // giảm dung lượng (0.0 - 1.0)
                .toOutputStream(outputStream);

        return outputStream.toByteArray();
    }

    // Resize theo width (giữ ratio)
    public byte[] resizeByWidth(MultipartFile file, int width) throws IOException {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

        Thumbnails.of(file.getInputStream())
                .width(width)
                .outputFormat("jpg")
                .outputQuality(0.8)
                .toOutputStream(outputStream);

        return outputStream.toByteArray();
    }

    // Convert MultipartFile → InputStream (để upload MinIO)
    public ByteArrayInputStream toInputStream(byte[] data) {
        return new ByteArrayInputStream(data);
    }
}
