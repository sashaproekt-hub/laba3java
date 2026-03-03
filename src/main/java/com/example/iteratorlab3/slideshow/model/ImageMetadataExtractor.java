package com.example.iteratorlab3.slideshow.model;

import com.drew.imaging.ImageMetadataReader;
import com.drew.metadata.Directory;
import com.drew.metadata.Metadata;
import com.drew.metadata.Tag;
import com.drew.metadata.exif.ExifSubIFDDirectory;
import com.drew.metadata.exif.GpsDirectory;

import java.io.File;
import java.util.Date;

public class ImageMetadataExtractor {

    public static String extractMetadata(File file) {
        StringBuilder sb = new StringBuilder();

        try {
            Metadata metadata = ImageMetadataReader.readMetadata(file);

            // 1. EXIF данные (как в SampleUsage)
            ExifSubIFDDirectory exifDir = metadata.getFirstDirectoryOfType(ExifSubIFDDirectory.class);
            if (exifDir != null) {
                Date date = exifDir.getDate(ExifSubIFDDirectory.TAG_DATETIME_ORIGINAL);
                if (date != null) {
                    sb.append("📅 Дата съёмки: ").append(date).append("\n");
                }

                String make = exifDir.getString(ExifSubIFDDirectory.TAG_MAKE);
                String model = exifDir.getString(ExifSubIFDDirectory.TAG_MODEL);
                if (make != null && model != null) {
                    sb.append("📷 Камера: ").append(make).append(" ").append(model).append("\n");
                } else if (make != null) {
                    sb.append("📷 Камера: ").append(make).append("\n");
                } else if (model != null) {
                    sb.append("📷 Камера: ").append(model).append("\n");
                }
            }

            // 2. GPS данные (как в GeoTagMapBuilder)
            GpsDirectory gpsDir = metadata.getFirstDirectoryOfType(GpsDirectory.class);
            if (gpsDir != null && gpsDir.getGeoLocation() != null) {
                sb.append("📍 GPS: ").append(gpsDir.getGeoLocation()).append("\n");
            }

            // 3. Если нужно ВСЕ данные (как в SampleUsage), раскомментируй:
            // for (Directory directory : metadata.getDirectories()) {
            //     for (Tag tag : directory.getTags()) {
            //         sb.append(tag).append("\n");
            //     }
            // }

        } catch (Exception e) {
            sb.append("❌ Ошибка: ").append(e.getMessage());
        }

        return sb.toString();
    }
}