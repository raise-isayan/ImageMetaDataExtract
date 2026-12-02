package metadata;

import com.drew.metadata.Directory;
import com.drew.metadata.Tag;
import extension.view.base.TableMapBase;
import java.util.logging.Logger;

/**
 *
 * @author isayan
 */
public class ImageMetaView implements TableMapBase {

    private final static Logger logger = Logger.getLogger(ImageMetaView.class.getName());

    private final Directory directory;
    private final Tag tag;

    public ImageMetaView(Directory directory, Tag tag) {
        this.directory = directory;
        this.tag = tag;
    }

    public String getDirectoryName() {
        return this.tag.getDirectoryName();
    }

    public String getTagName() {
        return this.tag.getTagName();
    }

    public String getTagType() {
        return this.directory.getString(this.tag.getTagType());
    }

    public String getDescription() {
        return (this.tag.getDescription() == null) ? "" : this.tag.getDescription();
    }

    public Directory getDirectory() {
        return this.directory;
    }

    public Tag getTag() {
        return this.tag;
    }

}
