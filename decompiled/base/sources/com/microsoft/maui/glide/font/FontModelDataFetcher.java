package com.microsoft.maui.glide.font;

import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.DataFetcher;

/* loaded from: classes2.dex */
public class FontModelDataFetcher implements DataFetcher {
    private final FontModel model;

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void cancel() {
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void cleanup() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FontModelDataFetcher(FontModel fontModel) {
        this.model = fontModel;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void loadData(Priority priority, DataFetcher.DataCallback dataCallback) {
        dataCallback.onDataReady(this.model);
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public Class getDataClass() {
        return FontModel.class;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public DataSource getDataSource() {
        return DataSource.LOCAL;
    }
}
