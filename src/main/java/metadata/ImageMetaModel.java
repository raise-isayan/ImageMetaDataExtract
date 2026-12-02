package metadata;

import extension.view.base.TableMapModel;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.table.TableModel;

/**
 *
 * @author isayan
 */
public class ImageMetaModel extends TableMapModel<ImageMetaView> {

    private final static Logger logger = Logger.getLogger(ImageMetaModel.class.getName());

    public ImageMetaModel(TableModel model) {
        super(ImageMetaView.class, model);
    }

    @Override
    protected Object getColumnValue(ImageMetaView msg, int column) {
        Object value = null;
        try {
            switch (column) {
                case 0: // DirectoryName
                {
                    value = msg.getDirectoryName();
                    break;
                }
                case 1: // TagName
                {
                    value = msg.getTagName();
                    break;
                }
                case 2: // TagType
                {
                    value = msg.getTagType();
                    break;
                }
                case 3: // Description
                {
                    value = msg.getDescription();
                    break;
                }
                default:
                    break;
            }
        } catch (Exception ex) {
            logger.log(Level.SEVERE, ex.getMessage(), ex);
        }
        return value;
    }

    @Override
    protected void setColumnValue(ImageMetaView msg, int column, Object value) {

    }

}
