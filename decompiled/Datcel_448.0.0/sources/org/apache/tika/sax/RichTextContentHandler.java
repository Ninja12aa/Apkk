package org.apache.tika.sax;

import B2.v;
import java.io.Writer;
import org.xml.sax.Attributes;

/* loaded from: classes.dex */
public class RichTextContentHandler extends WriteOutContentHandler {
    public RichTextContentHandler(Writer writer) {
        super(writer);
    }

    @Override // org.apache.tika.sax.ContentHandlerDecorator, org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startElement(String str, String str2, String str3, Attributes attributes) {
        super.startElement(str, str2, str3, attributes);
        if ("img".equals(str2) && attributes.getValue("alt") != null) {
            String k2 = v.k("[image: ", attributes.getValue("alt"), "]");
            characters(k2.toCharArray(), 0, k2.length());
        }
        if (!"a".equals(str2) || attributes.getValue("name") == null) {
            return;
        }
        String k8 = v.k("[bookmark: ", attributes.getValue("name"), "]");
        characters(k8.toCharArray(), 0, k8.length());
    }
}
