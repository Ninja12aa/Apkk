package org.apache.tika.fork;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import org.xml.sax.Attributes;
import org.xml.sax.ContentHandler;
import org.xml.sax.Locator;
import org.xml.sax.SAXException;

/* loaded from: classes.dex */
class ContentHandlerProxy implements ContentHandler, ForkProxy {
    public static final int CHARACTERS = 7;
    public static final int END_DOCUMENT = 2;
    public static final int END_ELEMENT = 6;
    public static final int END_PREFIX_MAPPING = 4;
    public static final int IGNORABLE_WHITESPACE = 8;
    public static final int PROCESSING_INSTRUCTION = 9;
    public static final int SKIPPED_ENTITY = 10;
    public static final int START_DOCUMENT = 1;
    public static final int START_ELEMENT = 5;
    public static final int START_PREFIX_MAPPING = 3;
    private static final long serialVersionUID = 737511106054617524L;
    private transient DataOutputStream output;
    private final int resource;

    public ContentHandlerProxy(int i9) {
        this.resource = i9;
    }

    private void doneSending() {
        try {
            this.output.flush();
        } catch (IOException e9) {
            throw new SAXException("Unexpected fork proxy problem", e9);
        }
    }

    private void sendCharacters(char[] cArr, int i9, int i10) {
        try {
            writeString(new String(cArr, i9, i10));
        } catch (IOException e9) {
            throw new SAXException("Unexpected fork proxy problem", e9);
        }
    }

    private void sendRequest(int i9) {
        try {
            this.output.writeByte(3);
            this.output.writeByte(this.resource);
            this.output.writeByte(i9);
        } catch (IOException e9) {
            throw new SAXException("Unexpected fork proxy problem", e9);
        }
    }

    private void sendString(String str) {
        try {
            if (str == null) {
                this.output.writeBoolean(false);
            } else {
                this.output.writeBoolean(true);
                writeString(str);
            }
        } catch (IOException e9) {
            throw new SAXException("Unexpected fork proxy problem", e9);
        }
    }

    private void writeString(String str) {
        int ceil = (int) Math.ceil(str.length() / 21845);
        this.output.writeInt(ceil);
        int i9 = 0;
        while (i9 < ceil) {
            this.output.writeUTF(str.substring(i9 * 21845, i9 < ceil + (-1) ? (i9 + 1) * 21845 : str.length()));
            i9++;
        }
    }

    @Override // org.xml.sax.ContentHandler
    public void characters(char[] cArr, int i9, int i10) {
        sendRequest(7);
        sendCharacters(cArr, i9, i10);
        doneSending();
    }

    @Override // org.xml.sax.ContentHandler
    public void endDocument() {
        sendRequest(2);
        doneSending();
    }

    @Override // org.xml.sax.ContentHandler
    public void endElement(String str, String str2, String str3) {
        sendRequest(6);
        sendString(str);
        sendString(str2);
        sendString(str3);
        doneSending();
    }

    @Override // org.xml.sax.ContentHandler
    public void endPrefixMapping(String str) {
        sendRequest(4);
        sendString(str);
        doneSending();
    }

    @Override // org.xml.sax.ContentHandler
    public void ignorableWhitespace(char[] cArr, int i9, int i10) {
        sendRequest(8);
        sendCharacters(cArr, i9, i10);
        doneSending();
    }

    @Override // org.apache.tika.fork.ForkProxy
    public void init(DataInputStream dataInputStream, DataOutputStream dataOutputStream) {
        this.output = dataOutputStream;
    }

    @Override // org.xml.sax.ContentHandler
    public void processingInstruction(String str, String str2) {
        sendRequest(9);
        sendString(str);
        sendString(str2);
        doneSending();
    }

    @Override // org.xml.sax.ContentHandler
    public void setDocumentLocator(Locator locator) {
    }

    @Override // org.xml.sax.ContentHandler
    public void skippedEntity(String str) {
        sendRequest(10);
        sendString(str);
        doneSending();
    }

    @Override // org.xml.sax.ContentHandler
    public void startDocument() {
        sendRequest(1);
        doneSending();
    }

    @Override // org.xml.sax.ContentHandler
    public void startElement(String str, String str2, String str3, Attributes attributes) {
        sendRequest(5);
        sendString(str);
        sendString(str2);
        sendString(str3);
        int length = attributes != null ? attributes.getLength() : -1;
        try {
            this.output.writeInt(length);
            for (int i9 = 0; i9 < length; i9++) {
                sendString(attributes.getURI(i9));
                sendString(attributes.getLocalName(i9));
                sendString(attributes.getQName(i9));
                sendString(attributes.getType(i9));
                sendString(attributes.getValue(i9));
            }
            doneSending();
        } catch (IOException e9) {
            throw new SAXException("Unexpected fork proxy problem", e9);
        }
    }

    @Override // org.xml.sax.ContentHandler
    public void startPrefixMapping(String str, String str2) {
        sendRequest(3);
        sendString(str);
        sendString(str2);
        doneSending();
    }
}
