package com.freshchat.consumer.sdk.c;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.freshchat.consumer.sdk.beans.Tag;
import com.freshchat.consumer.sdk.j.as;
import com.huawei.location.lite.common.log.logwrite.LogWriteConstants;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public class j extends b {
    private Context context;

    public j(Context context) {
        super(context);
        this.context = context.getApplicationContext();
    }

    public static String a(int i, Tag.TaggedType... taggedTypeArr) {
        if (i == 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder("name IN (");
        sb.append(as.a("?", LogWriteConstants.SPLIT, i));
        sb.append(")");
        if (taggedTypeArr != null && taggedTypeArr.length > 0) {
            sb.append(" AND tagged_type IN (");
            int length = taggedTypeArr.length;
            String str = "";
            int i2 = 0;
            while (i2 < length) {
                Tag.TaggedType taggedType = taggedTypeArr[i2];
                sb.append(str);
                sb.append("\"");
                sb.append(taggedType.asInt());
                sb.append("\"");
                i2++;
                str = LogWriteConstants.SPLIT;
            }
            sb.append(")");
        }
        return sb.toString();
    }

    @Override // com.freshchat.consumer.sdk.c.b
    protected Map<String, Integer> a(Cursor cursor) {
        return null;
    }

    public void a(Tag.TaggedType taggedType) {
        cs().delete("tags", "tagged_type = ? ", new String[]{Integer.toString(taggedType.asInt())});
    }

    public void f(List<Tag> list) {
        SQLiteStatement compileStatement = cs().compileStatement(new com.freshchat.consumer.sdk.c.a.l().cS());
        if (compileStatement != null) {
            for (int i = 0; i < list.size(); i++) {
                Tag tag = list.get(i);
                compileStatement.clearBindings();
                compileStatement.bindString(1, tag.getTagName());
                compileStatement.bindString(2, tag.getTaggedItemId());
                compileStatement.bindString(3, Integer.toString(tag.getTaggedItemType().asInt()));
                compileStatement.execute();
            }
            a(compileStatement);
        }
    }
}
