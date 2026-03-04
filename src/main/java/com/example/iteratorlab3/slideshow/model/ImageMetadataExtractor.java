package com.example.iteratorlab3.slideshow.model;

import com.drew.imaging.ImageMetadataReader;
import com.drew.metadata.Metadata;
import com.drew.metadata.exif.ExifSubIFDDirectory;
import com.drew.metadata.exif.GpsDirectory;

import java.io.File;
import java.util.Date;

public final class ImageMetadataExtractor {

    private ImageMetadataExtractor() {
    }

    public static String extractMetadata(File file) throws Exception {
        StringBuilder sb = new StringBuilder();

        Metadata metadata = ImageMetadataReader.readMetadata(file);

        ExifSubIFDDirectory exifDir =
                metadata.getFirstDirectoryOfType(ExifSubIFDDirectory.class);

        if (exifDir != null) {
            Date date = exifDir.getDate(ExifSubIFDDirectory.TAG_DATETIME_ORIGINAL);
            if (date != null) {
                sb.append("📅 Дата съёмки: ")
                        .append(date)
                        .append("\n");
            }

            String make = exifDir.getString(ExifSubIFDDirectory.TAG_MAKE);
            String model = exifDir.getString(ExifSubIFDDirectory.TAG_MODEL);

            if (make != null && model != null) {
                sb.append("📷 Камера: ")
                        .append(make)
                        .append(" ")
                        .append(model)
                        .append("\n");
            } else if (make != null) {
                sb.append("📷 Камера: ")
                        .append(make)
                        .append("\n");
            } else if (model != null) {
                sb.append("📷 Камера: ")
                        .append(model)
                        .append("\n");
            }
        }

        GpsDirectory gpsDir =
                metadata.getFirstDirectoryOfType(GpsDirectory.class);

        if (gpsDir != null && gpsDir.getGeoLocation() != null) {
            sb.append("📍 GPS: ")
                    .append(gpsDir.getGeoLocation())
                    .append("\n");
        }

        return sb.toString();
    }
}