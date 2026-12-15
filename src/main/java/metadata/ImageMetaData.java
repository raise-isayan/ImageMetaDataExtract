package metadata;

import com.drew.imaging.FileType;
import com.drew.imaging.FileTypeDetector;
import com.drew.metadata.Directory;
import com.drew.metadata.Metadata;
import com.drew.metadata.Tag;
import com.drew.metadata.file.FileTypeDirectory;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.logging.Logger;

/**
 *
 * @author isayan
 */
public class ImageMetaData {

    private final static Logger logger = Logger.getLogger(ImageMetaData.class.getName());

    private final Metadata metadata;

    public ImageMetaData(Metadata metadata) {
        this.metadata = metadata;
    }

    public List getMetaDirectoryNames() {
        return Arrays.asList(this.metadata.getDirectories());
    }

    public Map<String, List<ImageMetaView>> getMetaDataGrop() {
        Map<String, List<ImageMetaView>> group = new TreeMap<>();
        for (Directory directory : this.metadata.getDirectories()) {
            List<ImageMetaView> views = new ArrayList<>();
            for (Tag tag : directory.getTags()) {
                views.add(new ImageMetaView(directory, tag));
            }
            group.put(directory.getName(), views);
        }
        return group;
    }

    public List<ImageMetaView> getMetaData() {
        List<ImageMetaView> views = new ArrayList<>();
        for (Directory directory : this.metadata.getDirectories()) {
            for (Tag tag : directory.getTags()) {
                views.add(new ImageMetaView(directory, tag));
            }
        }
        return views;
    }

    public boolean hasMetaData() {
        List<ImageMetaView> views = getMetaData();
        return !views.isEmpty();
    }

    public boolean hasErrors() {
        return this.metadata.hasErrors();
    }

    public FileType getFileType() {
        FileType fileType = FileType.Unknown;
        String fileTypeName = getFileTypeName();
        FileType[] types = FileType.values();
        for (FileType t : types) {
            if (t.getName().equals(fileTypeName)) {
                fileType = t;
                break;
            }
        }
        return fileType;
    }

    public String getFileTypeName() {
        FileTypeDirectory fileType = metadata.getFirstDirectoryOfType(FileTypeDirectory.class);
        return fileType.getString(FileTypeDirectory.TAG_DETECTED_FILE_TYPE_NAME);
    }

    public String getFileTypeExtension() {
        FileTypeDirectory fileType = metadata.getFirstDirectoryOfType(FileTypeDirectory.class);
        return fileType.getString(FileTypeDirectory.TAG_EXPECTED_FILE_NAME_EXTENSION);
    }

    public String getFileMimeType() {
        FileTypeDirectory fileType = metadata.getFirstDirectoryOfType(FileTypeDirectory.class);
        return fileType.getString(FileTypeDirectory.TAG_DETECTED_FILE_MIME_TYPE);
    }

    private final static EnumSet<FileType> SUPPORT_FILE_TYPES = EnumSet.of(
            FileType.Jpeg,
            FileType.Tiff,
            FileType.Psd,
            FileType.Dng,
            FileType.Png,
            FileType.Bmp,
            FileType.Gif,
            FileType.Ico,
            FileType.Pcx,
            FileType.Riff,
            FileType.Wav,
            FileType.Avi,
            FileType.WebP,
            FileType.QuickTime,
            FileType.Mp4,
            FileType.Heif,
            FileType.Avif,
            FileType.Eps,
            FileType.Mp3,
            FileType.Arw,
            FileType.Crw,
            FileType.Cr2,
            FileType.Nef,
            FileType.Orf,
            FileType.Raf,
            FileType.Rw2,
            FileType.Crx,
            FileType.GoPro,
            FileType.Kdc,
            FileType.ThreeFR,
            FileType.Pef,
            FileType.Srw,
            FileType.Aac,
            FileType.Asf,
            FileType.Cfbf,
            FileType.Flv,
            FileType.Indd,
            FileType.Mxf,
            FileType.Pdf,
            FileType.Qxp,
            FileType.Ram,
            FileType.Rtf,
            FileType.Sit,
            FileType.Sitx,
            FileType.Swf,
            FileType.Vob,
            FileType.Zip
    );

    public static boolean supportFileType(FileType fileType) {
        return SUPPORT_FILE_TYPES.contains(fileType);
    }

    public static boolean supportMimeType(String mimeType) {
        for (Iterator<FileType> ite = SUPPORT_FILE_TYPES.iterator(); ite.hasNext();) {
            FileType fileType = ite.next();
            if (fileType.getMimeType().equals(mimeType)) {
                return true;
            }
        }
        return false;
    }

    public static FileType detectFileType(BufferedInputStream istm) throws IOException {
        return FileTypeDetector.detectFileType(istm);
    }

    public static FileType detectFileType(InputStream istm) throws IOException {
        return FileTypeDetector.detectFileType(istm);
    }

}
