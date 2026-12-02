package com.freshchat.consumer.sdk.c;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.net.Uri;
import com.freshchat.consumer.sdk.beans.Article;
import com.freshchat.consumer.sdk.beans.Category;
import com.freshchat.consumer.sdk.beans.Tag;
import com.freshchat.consumer.sdk.j.as;
import com.freshchat.consumer.sdk.j.aw;
import com.huawei.location.lite.common.log.logwrite.LogWriteConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public class i extends b {
    public static final Uri en = Uri.parse("sqlite://com.freshchat.consumer.sdk.model/articles");
    private static final String[] eo = new com.freshchat.consumer.sdk.c.a.a().cR();
    private static final String[] ep = new com.freshchat.consumer.sdk.c.a.d().cR();
    private Context context;

    public i(Context context) {
        super(context);
        this.context = context.getApplicationContext();
    }

    private Cursor ac(String str) {
        return cs().query("articles", eo, "_id=?", new String[]{str}, null, null, null);
    }

    private Cursor cL() {
        return cs().query("articles", eo, null, null, null, null, "position");
    }

    private List<Article> g(Cursor cursor) {
        return b(cursor) ? j(cursor, i(cursor)) : new ArrayList();
    }

    /* JADX WARN: Code restructure failed: missing block: B:2:0x0009, code lost:
    
        if (d(r4) != false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:3:0x000b, code lost:
    
        r1 = new com.freshchat.consumer.sdk.beans.Category();
        r1.setId(r4.getString(r5.get("_id").intValue()));
        r1.setTitle(r4.getString(r5.get("title").intValue()));
        r1.setPosition(r4.getInt(r5.get("position").intValue()));
        r1.setIconUrl(r4.getString(r5.get("icon_url").intValue()));
        r1.setDescription(r4.getString(r5.get("description").intValue()));
        r1.setCategoryAlias(r4.getString(r5.get("category_alias").intValue()));
        r0.add(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x008b, code lost:
    
        if (r4.moveToNext() != false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x008d, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private List<Category> h(Cursor cursor, Map<String, Integer> map) {
        ArrayList arrayList = new ArrayList();
    }

    private Map<String, Integer> h(Cursor cursor) {
        HashMap hashMap = new HashMap();
        if (d(cursor)) {
            hashMap.put("_id", Integer.valueOf(cursor.getColumnIndex("_id")));
            hashMap.put("title", Integer.valueOf(cursor.getColumnIndex("title")));
            hashMap.put("position", Integer.valueOf(cursor.getColumnIndex("position")));
            hashMap.put("icon_url", Integer.valueOf(cursor.getColumnIndex("icon_url")));
            hashMap.put("description", Integer.valueOf(cursor.getColumnIndex("description")));
            hashMap.put("category_alias", Integer.valueOf(cursor.getColumnIndex("category_alias")));
        }
        return hashMap;
    }

    /* JADX WARN: Code restructure failed: missing block: B:2:0x0009, code lost:
    
        if (d(r3) != false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:3:0x000b, code lost:
    
        r0.add(r3.getString(r4.get("_id").intValue()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0022, code lost:
    
        if (r3.moveToNext() != false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0024, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private List<String> i(Cursor cursor, Map<String, Integer> map) {
        ArrayList arrayList = new ArrayList();
    }

    private Map<String, Integer> i(Cursor cursor) {
        HashMap hashMap = new HashMap();
        if (d(cursor)) {
            hashMap.put("_id", Integer.valueOf(cursor.getColumnIndex("_id")));
            hashMap.put("category_id", Integer.valueOf(cursor.getColumnIndex("category_id")));
            hashMap.put("title", Integer.valueOf(cursor.getColumnIndex("title")));
            hashMap.put("content", Integer.valueOf(cursor.getColumnIndex("content")));
            hashMap.put("article_alias", Integer.valueOf(cursor.getColumnIndex("article_alias")));
        }
        return hashMap;
    }

    private Cursor j(List<String> list) {
        if (com.freshchat.consumer.sdk.j.k.isEmpty(list)) {
            return null;
        }
        return cs().rawQuery(" SELECT DISTINCT a.*  FROM articles as a  INNER JOIN categories as c  ON (a.category_id = c._id), (SELECT *  FROM tags WHERE " + j.a(com.freshchat.consumer.sdk.j.k.b(list), Tag.TaggedType.CATEGORY, Tag.TaggedType.ARTICLE) + ") AS matching_tags  WHERE  (  matching_tags.tagged_type = '" + Tag.TaggedType.ARTICLE.asInt() + "' AND  matching_tags.tagged_id = a._id )  OR  (  matching_tags.tagged_type = '" + Tag.TaggedType.CATEGORY.asInt() + "' AND  matching_tags.tagged_id = a.category_id )  ORDER BY c.position,a.position", (String[]) list.toArray(new String[0]));
    }

    /* JADX WARN: Code restructure failed: missing block: B:2:0x0009, code lost:
    
        if (d(r3) != false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:3:0x000b, code lost:
    
        r0.add(l(r3, r4));
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0016, code lost:
    
        if (r3.moveToNext() != false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0018, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private List<Article> j(Cursor cursor, Map<String, Integer> map) {
        ArrayList arrayList = new ArrayList();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001e, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:2:0x0009, code lost:
    
        if (d(r3) != false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:3:0x000b, code lost:
    
        r1 = l(r3, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x000f, code lost:
    
        if (r1 == null) goto L7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0011, code lost:
    
        r0.add(r1.getId());
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x001c, code lost:
    
        if (r3.moveToNext() != false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private List<String> k(Cursor cursor, Map<String, Integer> map) {
        ArrayList arrayList = new ArrayList();
    }

    private Article l(Cursor cursor, Map<String, Integer> map) {
        if (!d(cursor)) {
            return null;
        }
        String string = cursor.getString(map.get("_id").intValue());
        String string2 = cursor.getString(map.get("category_id").intValue());
        String string3 = cursor.getString(map.get("title").intValue());
        String string4 = cursor.getString(map.get("content").intValue());
        String string5 = cursor.getString(map.get("article_alias").intValue());
        Article article = new Article();
        article.setId(string);
        article.setCategoryId(string2);
        article.setTitle(string3);
        article.setDescription(string4);
        article.setArticleAlias(string5);
        return article;
    }

    private Cursor m(List<String> list) {
        if (com.freshchat.consumer.sdk.j.k.isEmpty(list)) {
            return null;
        }
        return cs().rawQuery(" SELECT DISTINCT c.*  FROM categories as c  INNER JOIN articles as a  ON ( c._id = a.category_id), (SELECT DISTINCT tagged_id FROM tags WHERE " + j.a(com.freshchat.consumer.sdk.j.k.b(list), Tag.TaggedType.CATEGORY) + ") AS matching_tags  WHERE matching_tags.tagged_id = c._id ORDER BY c.position", (String[]) list.toArray(new String[0]));
    }

    private void n(List<Article> list) {
        SQLiteStatement compileStatement = cs().compileStatement(new com.freshchat.consumer.sdk.c.a.a().cS());
        for (Article article : list) {
            compileStatement.clearBindings();
            compileStatement.bindString(1, article.getId());
            compileStatement.bindString(2, article.getCategoryId());
            compileStatement.bindString(3, article.getTitle());
            compileStatement.bindString(4, article.getDescription());
            compileStatement.bindString(5, Integer.toString(article.getPosition()));
            compileStatement.bindString(6, article.getUpdatedAt());
            compileStatement.bindString(7, article.getArticleAlias() == null ? "" : article.getArticleAlias());
            compileStatement.execute();
        }
        a(compileStatement);
    }

    private void o(List<Category> list) {
        SQLiteStatement compileStatement = cs().compileStatement(new com.freshchat.consumer.sdk.c.a.d().cS());
        for (Category category : list) {
            compileStatement.clearBindings();
            compileStatement.bindString(1, category.getId());
            compileStatement.bindString(2, category.getTitle());
            compileStatement.bindString(3, category.getDescription());
            String str = "";
            compileStatement.bindString(4, category.getIconUrl() == null ? "" : category.getIconUrl());
            compileStatement.bindString(5, Integer.toString(category.getPosition()));
            compileStatement.bindString(6, Long.toString(category.getUpdatedAt()));
            if (category.getCategoryAlias() != null) {
                str = category.getCategoryAlias();
            }
            compileStatement.bindString(7, str);
            compileStatement.execute();
        }
        a(compileStatement);
    }

    public Category Y(String str) {
        Throwable th;
        Cursor cursor;
        try {
        } catch (Exception e) {
            e = e;
            cursor = null;
        } catch (Throwable th2) {
            th = th2;
            cursor = null;
            c(cursor);
            throw th;
        }
        if (as.isEmpty(str)) {
            c(null);
            return null;
        }
        cursor = cs().query("categories", ep, "_id=?", new String[]{str}, null, null, null);
        try {
            try {
                if (b(cursor)) {
                    List<Category> h = h(cursor, h(cursor));
                    if (com.freshchat.consumer.sdk.j.k.a(h)) {
                        Category category = h.get(0);
                        c(cursor);
                        return category;
                    }
                }
            } catch (Exception e2) {
                e = e2;
                com.freshchat.consumer.sdk.j.q.a(e);
                c(cursor);
                return null;
            }
            c(cursor);
            return null;
        } catch (Throwable th3) {
            th = th3;
            c(cursor);
            throw th;
        }
    }

    @Override // com.freshchat.consumer.sdk.c.b
    protected Map<String, Integer> a(Cursor cursor) {
        return null;
    }

    public void a(List<Category> list, List<Article> list2, List<Tag> list3) {
        SQLiteDatabase cs = cs();
        cs.beginTransaction();
        try {
            try {
                cs.delete("articles", null, null);
                cs.delete("categories", null, null);
                j jVar = new j(this.context);
                jVar.a(Tag.TaggedType.CATEGORY);
                jVar.a(Tag.TaggedType.ARTICLE);
                if (com.freshchat.consumer.sdk.j.k.a(list)) {
                    o(list);
                    if (com.freshchat.consumer.sdk.j.k.a(list2)) {
                        n(list2);
                    }
                    if (com.freshchat.consumer.sdk.j.k.a(list3)) {
                        jVar.f(list3);
                    }
                }
                cs.setTransactionSuccessful();
            } catch (Exception e) {
                com.freshchat.consumer.sdk.j.q.a(e);
                throw e;
            }
        } finally {
            cs.endTransaction();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v4, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v7, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r4v9 */
    public Article ab(String str) {
        Throwable th;
        Cursor cursor;
        Article article = null;
        try {
            try {
                cursor = ac(str);
                try {
                    boolean b = b(cursor);
                    str = cursor;
                    if (b) {
                        article = l(cursor, i(cursor));
                        str = cursor;
                    }
                } catch (Exception e) {
                    e = e;
                    com.freshchat.consumer.sdk.j.q.a(e);
                    str = cursor;
                    c(str);
                    return article;
                }
            } catch (Throwable th2) {
                th = th2;
                c(str);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
            str = 0;
            c(str);
            throw th;
        }
        c(str);
        return article;
    }

    public List<Category> cJ() {
        List<Category> arrayList = new ArrayList<>();
        Cursor cursor = null;
        try {
            try {
                cursor = cs().rawQuery("SELECT * FROM categories WHERE _id IN (SELECT DISTINCT category_id FROM articles) ORDER BY position", null);
                if (b(cursor)) {
                    arrayList = h(cursor, h(cursor));
                }
            } catch (Exception e) {
                com.freshchat.consumer.sdk.j.q.a(e);
            }
            return arrayList;
        } finally {
            c(cursor);
        }
    }

    public List<Article> cK() {
        List<Article> arrayList = new ArrayList<>();
        Cursor cursor = null;
        try {
            try {
                cursor = cL();
                arrayList = g(cursor);
            } catch (Exception e) {
                com.freshchat.consumer.sdk.j.q.a(e);
            }
            return arrayList;
        } finally {
            c(cursor);
        }
    }

    public void cM() {
        if (aw.fI()) {
            this.context.getContentResolver().notifyChange(en, null);
        }
    }

    public List<String> h(List<String> list) {
        List<String> arrayList = new ArrayList<>();
        Cursor cursor = null;
        try {
            try {
                cursor = j(list);
                if (b(cursor)) {
                    arrayList = k(cursor, i(cursor));
                }
            } catch (Exception e) {
                com.freshchat.consumer.sdk.j.q.a(e);
            }
            return arrayList;
        } finally {
            c(cursor);
        }
    }

    public List<Article> i(List<String> list) {
        List<Article> arrayList = new ArrayList<>();
        Cursor cursor = null;
        try {
            try {
                cursor = j(list);
                arrayList = g(cursor);
            } catch (Exception e) {
                com.freshchat.consumer.sdk.j.q.a(e);
            }
            return arrayList;
        } finally {
            c(cursor);
        }
    }

    public List<String> k(List<String> list) {
        List<String> arrayList = new ArrayList<>();
        Cursor cursor = null;
        try {
            try {
                cursor = m(list);
                if (b(cursor)) {
                    arrayList = i(cursor, h(cursor));
                }
            } catch (Exception e) {
                com.freshchat.consumer.sdk.j.q.a(e);
            }
            return arrayList;
        } finally {
            c(cursor);
        }
    }

    public List<Category> l(List<String> list) {
        List<Category> arrayList = new ArrayList<>();
        Cursor cursor = null;
        try {
            try {
                cursor = m(list);
                if (b(cursor)) {
                    arrayList = h(cursor, h(cursor));
                }
            } catch (Exception e) {
                com.freshchat.consumer.sdk.j.q.a(e);
            }
            return arrayList;
        } finally {
            c(cursor);
        }
    }

    public List<Article> v(List<String> list) {
        String str = " SELECT * FROM articles WHERE category_id IN ( " + as.a("?", LogWriteConstants.SPLIT, com.freshchat.consumer.sdk.j.k.b(list)) + " ) ORDER BY position";
        List<Article> arrayList = new ArrayList<>();
        Cursor cursor = null;
        try {
            try {
                cursor = cs().rawQuery(str, (String[]) list.toArray(new String[0]));
                arrayList = g(cursor);
            } catch (Exception e) {
                com.freshchat.consumer.sdk.j.q.a(e);
            }
            return arrayList;
        } finally {
            c(cursor);
        }
    }
}
