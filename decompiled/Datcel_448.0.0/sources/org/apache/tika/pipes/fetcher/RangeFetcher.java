package org.apache.tika.pipes.fetcher;

import java.io.InputStream;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.parser.ParseContext;

/* loaded from: classes.dex */
public interface RangeFetcher extends Fetcher {
    default InputStream fetch(String str, long j9, long j10, Metadata metadata) {
        return fetch(str, j9, j10, metadata, new ParseContext());
    }

    InputStream fetch(String str, long j9, long j10, Metadata metadata, ParseContext parseContext);
}
