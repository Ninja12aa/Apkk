package org.apache.tika.mime;

import U4.e;
import h8.g;
import h8.h;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.xml.namespace.QName;
import org.apache.tika.Tika;
import org.apache.tika.detect.Detector;
import org.apache.tika.detect.TextDetector;
import org.apache.tika.detect.XmlRootExtractor;
import org.apache.tika.metadata.HttpHeaders;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.metadata.TikaCoreProperties;

/* loaded from: classes.dex */
public final class MimeTypes implements Detector, Serializable {
    private static final Map<ClassLoader, MimeTypes> CLASSLOADER_SPECIFIC_DEFAULT_TYPES = new HashMap();
    private static MimeTypes DEFAULT_TYPES = null;
    public static final String OCTET_STREAM = "application/octet-stream";
    public static final String PLAIN_TEXT = "text/plain";
    public static final String XML = "application/xml";
    private static final long serialVersionUID = -1350863170146349036L;
    private final MimeType htmlMimeType;
    private final List<Magic> magics;
    private final Patterns patterns;
    private final MediaTypeRegistry registry;
    private final MimeType rootMimeType;
    private final List<MimeType> rootMimeTypeL;
    private final MimeType textMimeType;
    private final Map<MediaType, MimeType> types;
    private final MimeType xmlMimeType;
    private final List<MimeType> xmls;

    public MimeTypes() {
        MediaTypeRegistry mediaTypeRegistry = new MediaTypeRegistry();
        this.registry = mediaTypeRegistry;
        this.types = new HashMap();
        this.patterns = new Patterns(mediaTypeRegistry);
        this.magics = new ArrayList();
        this.xmls = new ArrayList();
        MimeType mimeType = new MimeType(MediaType.OCTET_STREAM);
        this.rootMimeType = mimeType;
        MimeType mimeType2 = new MimeType(MediaType.TEXT_PLAIN);
        this.textMimeType = mimeType2;
        this.htmlMimeType = new MimeType(MediaType.TEXT_HTML);
        MimeType mimeType3 = new MimeType(MediaType.APPLICATION_XML);
        this.xmlMimeType = mimeType3;
        this.rootMimeTypeL = Collections.singletonList(mimeType);
        add(mimeType);
        add(mimeType2);
        add(mimeType3);
    }

    private List<MimeType> applyHint(List<MimeType> list, MimeType mimeType) {
        if (list == null || list.isEmpty()) {
            return Collections.singletonList(mimeType);
        }
        for (MimeType mimeType2 : list) {
            if (mimeType.equals(mimeType2) || this.registry.isSpecializationOf(mimeType.getType(), mimeType2.getType())) {
                return Collections.singletonList(mimeType);
            }
        }
        return list;
    }

    public static synchronized MimeTypes getDefaultMimeTypes() {
        MimeTypes defaultMimeTypes;
        synchronized (MimeTypes.class) {
            defaultMimeTypes = getDefaultMimeTypes(null);
        }
        return defaultMimeTypes;
    }

    public void add(MimeType mimeType) {
        this.registry.addType(mimeType.getType());
        this.types.put(mimeType.getType(), mimeType);
        if (mimeType.hasMagic()) {
            this.magics.addAll(mimeType.getMagics());
        }
        if (mimeType.hasRootXML()) {
            this.xmls.add(mimeType);
        }
    }

    public synchronized void addAlias(MimeType mimeType, MediaType mediaType) {
        this.registry.addAlias(mimeType.getType(), mediaType);
    }

    public void addPattern(MimeType mimeType, String str) {
        addPattern(mimeType, str, false);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:23|24|(2:26|(6:28|29|30|(1:34)|36|(2:38|(1:42))))|45|29|30|(2:32|34)|36|(0)) */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0058  */
    @Override // org.apache.tika.detect.Detector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MediaType detect(InputStream inputStream, Metadata metadata) {
        List<MimeType> list;
        boolean z8;
        URI uri;
        String scheme;
        String path;
        int lastIndexOf;
        String str = null;
        if (inputStream != null) {
            inputStream.mark(getMinLength());
            try {
                list = getMimeType(readMagicHeader(inputStream));
            } finally {
                inputStream.reset();
            }
        } else {
            list = null;
        }
        String str2 = metadata.get(TikaCoreProperties.RESOURCE_NAME_KEY);
        if (str2 != null) {
            try {
                uri = new URI(str2);
                scheme = uri.getScheme();
            } catch (URISyntaxException unused) {
                z8 = false;
            }
            if (scheme != null) {
                if (scheme.startsWith("http")) {
                    z8 = true;
                    path = uri.getPath();
                    if (path != null && (lastIndexOf = path.lastIndexOf(47) + 1) < path.length()) {
                        str = path.substring(lastIndexOf);
                    }
                    str2 = str;
                    if (str2 != null) {
                        MimeType mimeType = getMimeType(str2);
                        if (!z8 || !mimeType.isInterpreted()) {
                            list = applyHint(list, mimeType);
                        }
                    }
                }
            }
            z8 = false;
            path = uri.getPath();
            if (path != null) {
                str = path.substring(lastIndexOf);
            }
            str2 = str;
            if (str2 != null) {
            }
        }
        String str3 = metadata.get(HttpHeaders.CONTENT_TYPE);
        if (str3 != null) {
            try {
                list = applyHint(list, forName(str3));
            } catch (MimeTypeException unused2) {
            }
        }
        return (list == null || list.isEmpty()) ? MediaType.OCTET_STREAM : list.get(0).getType();
    }

    public MimeType forName(String str) {
        MimeType mimeType;
        MediaType parse = MediaType.parse(str);
        if (parse == null) {
            throw new MimeTypeException(e.h("Invalid media type name: ", str));
        }
        MediaType normalize = this.registry.normalize(parse);
        MimeType mimeType2 = this.types.get(normalize);
        if (mimeType2 != null) {
            return mimeType2;
        }
        synchronized (this) {
            try {
                mimeType = this.types.get(normalize);
                if (mimeType == null) {
                    mimeType = new MimeType(parse);
                    add(mimeType);
                    this.types.put(parse, mimeType);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mimeType;
    }

    public MediaTypeRegistry getMediaTypeRegistry() {
        return this.registry;
    }

    @Deprecated
    public MimeType getMimeType(String str) {
        MimeType matches = this.patterns.matches(str);
        if (matches != null) {
            return matches;
        }
        MimeType matches2 = this.patterns.matches(str.toLowerCase(Locale.ENGLISH));
        return matches2 != null ? matches2 : this.rootMimeType;
    }

    public int getMinLength() {
        return 65536;
    }

    public MimeType getRegisteredMimeType(String str) {
        MediaType parse = MediaType.parse(str);
        if (parse == null) {
            throw new MimeTypeException(e.h("Invalid media type name: ", str));
        }
        MediaType normalize = this.registry.normalize(parse);
        MimeType mimeType = this.types.get(normalize);
        if (mimeType != null) {
            return mimeType;
        }
        if (normalize.hasParameters()) {
            return this.types.get(normalize.getBaseType());
        }
        return null;
    }

    public void init() {
        for (MimeType mimeType : this.types.values()) {
            this.magics.addAll(mimeType.getMagics());
            if (mimeType.hasRootXML()) {
                this.xmls.add(mimeType);
            }
        }
        Collections.sort(this.magics);
        Collections.sort(this.xmls);
    }

    public byte[] readMagicHeader(InputStream inputStream) {
        if (inputStream == null) {
            throw new IllegalArgumentException("InputStream is missing");
        }
        int minLength = getMinLength();
        byte[] bArr = new byte[minLength];
        int read = inputStream.read(bArr);
        int i9 = 0;
        while (read != -1) {
            i9 += read;
            if (i9 == minLength) {
                return bArr;
            }
            read = inputStream.read(bArr, i9, minLength - i9);
        }
        byte[] bArr2 = new byte[i9];
        System.arraycopy(bArr, 0, bArr2, 0, i9);
        return bArr2;
    }

    public synchronized void setSuperType(MimeType mimeType, MediaType mediaType) {
        this.registry.addSuperType(mimeType.getType(), mediaType);
    }

    public static synchronized MimeTypes getDefaultMimeTypes(ClassLoader classLoader) {
        MimeTypes mimeTypes;
        synchronized (MimeTypes.class) {
            mimeTypes = DEFAULT_TYPES;
            if (classLoader != null) {
                mimeTypes = CLASSLOADER_SPECIFIC_DEFAULT_TYPES.get(classLoader);
            }
            if (mimeTypes == null) {
                try {
                    try {
                        mimeTypes = MimeTypesFactory.create("tika-mimetypes.xml", "custom-mimetypes.xml", classLoader);
                        if (classLoader == null) {
                            DEFAULT_TYPES = mimeTypes;
                        } else {
                            CLASSLOADER_SPECIFIC_DEFAULT_TYPES.put(classLoader, mimeTypes);
                        }
                    } catch (IOException e9) {
                        throw new RuntimeException("Unable to read the default media type registry", e9);
                    }
                } catch (MimeTypeException e10) {
                    throw new RuntimeException("Unable to parse the default media type registry", e10);
                }
            }
        }
        return mimeTypes;
    }

    public void addPattern(MimeType mimeType, String str, boolean z8) {
        this.patterns.add(str, z8, mimeType);
    }

    @Deprecated
    public MimeType getMimeType(File file) {
        return forName(new Tika(this).detect(file));
    }

    public List<MimeType> getMimeType(byte[] bArr) {
        if (bArr != null) {
            if (bArr.length == 0) {
                return this.rootMimeTypeL;
            }
            ArrayList arrayList = new ArrayList(1);
            int i9 = -1;
            for (Magic magic : this.magics) {
                if (i9 > 0 && i9 > magic.getPriority()) {
                    break;
                }
                if (magic.eval(bArr)) {
                    arrayList.add(magic.getType());
                    i9 = magic.getPriority();
                }
            }
            if (!arrayList.isEmpty()) {
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    MimeType mimeType = (MimeType) arrayList.get(i10);
                    if (XML.equals(mimeType.getName()) || "text/html".equals(mimeType.getName())) {
                        QName extractRootElement = new XmlRootExtractor().extractRootElement(bArr);
                        if (extractRootElement != null) {
                            Iterator<MimeType> it = this.xmls.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    MimeType next = it.next();
                                    if (next.matchesXML(extractRootElement.getNamespaceURI(), extractRootElement.getLocalPart())) {
                                        arrayList.set(i10, next);
                                        break;
                                    }
                                }
                            }
                        } else if (XML.equals(mimeType.getName())) {
                            Iterator<Magic> it2 = this.magics.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    Magic next2 = it2.next();
                                    if (next2.getType().equals(this.htmlMimeType) && next2.eval(bArr)) {
                                        arrayList.set(i10, this.htmlMimeType);
                                        break;
                                    }
                                } else {
                                    arrayList.set(i10, this.textMimeType);
                                    break;
                                }
                            }
                        }
                    }
                }
                return arrayList;
            }
            try {
                TextDetector textDetector = new TextDetector(getMinLength());
                int i11 = h.f12407e;
                g gVar = new g();
                gVar.I(bArr);
                return Collections.singletonList(forName(textDetector.detect(gVar.H(), new Metadata()).toString()));
            } catch (Exception unused) {
                return this.rootMimeTypeL;
            }
        }
        throw new IllegalArgumentException("Data is missing");
    }
}
