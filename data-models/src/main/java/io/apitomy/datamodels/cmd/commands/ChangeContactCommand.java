package io.apitomy.datamodels.cmd.commands;

import com.fasterxml.jackson.databind.node.ObjectNode;
import io.apitomy.datamodels.Library;
import io.apitomy.datamodels.cmd.AbstractCommand;
import io.apitomy.datamodels.models.Contact;
import io.apitomy.datamodels.models.Document;
import io.apitomy.datamodels.models.Info;
import io.apitomy.datamodels.util.LoggerUtil;
import io.apitomy.datamodels.util.ModelTypeUtil;
import io.apitomy.datamodels.util.NodeUtil;

/**
 * @author eric.wittmann@gmail.com
 */
public class ChangeContactCommand extends AbstractCommand {

    public String _newName;
    public String _newEmail;
    public String _newUrl;

    public ObjectNode _oldContact;
    public boolean _nullInfo;

    public ChangeContactCommand() {
    }

    public ChangeContactCommand(String name, String email, String url) {
        this._newName = name;
        this._newEmail = email;
        this._newUrl = url;
    }

    @Override
    public void execute(Document document) {
        LoggerUtil.info("[ChangeContactCommand] Executing.");
        if (ModelTypeUtil.isJsonSchemaModel(document) || ModelTypeUtil.isArazzoModel(document)) {
            return;
        }
        this._oldContact = null;
        this._nullInfo = false;

        Info info = (Info) NodeUtil.getProperty(document, "info");
        if (this.isNullOrUndefined(info)) {
            this._nullInfo = true;
            Info newInfo = (Info) NodeUtil.invokeMethod(document, "createInfo");
            NodeUtil.setProperty(document, "info", newInfo);
            this._oldContact = null;
            info = newInfo;
        } else {
            this._oldContact = null;
            Contact existingContact = (Contact) NodeUtil.getProperty(info, "contact");
            if (NodeUtil.isDefined(existingContact)) {
                this._oldContact = Library.writeNode(existingContact);
            }
        }

        Contact contact = (Contact) NodeUtil.invokeMethod(info, "createContact");
        NodeUtil.setProperty(info, "contact", contact);
        contact.setName(this._newName);
        contact.setUrl(this._newUrl);
        contact.setEmail(this._newEmail);
    }

    @Override
    public void undo(Document document) {
        LoggerUtil.info("[ChangeContactCommand] Reverting.");
        if (ModelTypeUtil.isJsonSchemaModel(document) || ModelTypeUtil.isArazzoModel(document)) {
            return;
        }
        Info info = (Info) NodeUtil.getProperty(document, "info");
        if (this._nullInfo) {
            NodeUtil.setProperty(document, "info", null);
        } else if (NodeUtil.isDefined(this._oldContact)) {
            Contact contact = (Contact) NodeUtil.invokeMethod(info, "createContact");
            NodeUtil.setProperty(info, "contact", contact);
            Library.readNode(this._oldContact, contact);
        } else {
            NodeUtil.setProperty(info, "contact", null);
        }
    }

}
