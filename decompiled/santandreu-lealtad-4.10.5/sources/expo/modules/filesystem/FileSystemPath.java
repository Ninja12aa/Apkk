package expo.modules.filesystem;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import com.facebook.share.internal.ShareConstants;
import expo.modules.filesystem.unifiedfile.AssetFile;
import expo.modules.filesystem.unifiedfile.ContentProviderFile;
import expo.modules.filesystem.unifiedfile.JavaFile;
import expo.modules.filesystem.unifiedfile.SAFDocumentFile;
import expo.modules.filesystem.unifiedfile.UnifiedFileInterface;
import expo.modules.kotlin.AppContext;
import expo.modules.kotlin.exception.Exceptions;
import expo.modules.kotlin.services.FilePermissionService;
import expo.modules.kotlin.sharedobjects.SharedObject;
import java.io.File;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import org.apache.commons.io.IOUtils;

/* compiled from: FileSystemPath.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0012\u001a\u00020\u0013J\b\u0010\u0014\u001a\u00020\u0013H&J\u000e\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0000J\u000e\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u0019J\u0018\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u000e\u0010\u001f\u001a\u00020\u00132\u0006\u0010 \u001a\u00020!J\u001e\u0010\"\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u00002\u0006\u0010 \u001a\u00020$H\u0086@¢\u0006\u0002\u0010%J\u001e\u0010&\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u00002\u0006\u0010 \u001a\u00020$H\u0086@¢\u0006\u0002\u0010%J\u000e\u0010'\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u001eJ\u0010\u0010)\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\u001eH\u0002R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u000b\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010*\u001a\u0004\u0018\u00010+8F¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0013\u0010.\u001a\u0004\u0018\u00010+8F¢\u0006\u0006\u001a\u0004\b/\u0010-¨\u00060"}, d2 = {"Lexpo/modules/filesystem/FileSystemPath;", "Lexpo/modules/kotlin/sharedobjects/SharedObject;", ShareConstants.MEDIA_URI, "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "getUri", "()Landroid/net/Uri;", "setUri", "fileAdapter", "Lexpo/modules/filesystem/unifiedfile/UnifiedFileInterface;", "file", "getFile", "()Lexpo/modules/filesystem/unifiedfile/UnifiedFileInterface;", "javaFile", "Ljava/io/File;", "getJavaFile", "()Ljava/io/File;", "delete", "", "validateType", "getMoveOrCopyPath", "destination", "validatePermission", "permission", "Lexpo/modules/kotlin/services/FilePermissionService$Permission;", "checkPermission", "", "checkPermissionForPath", "path", "", "validateCanCreate", "options", "Lexpo/modules/filesystem/CreateOptions;", "copy", "to", "Lexpo/modules/filesystem/RelocationOptions;", "(Lexpo/modules/filesystem/FileSystemPath;Lexpo/modules/filesystem/RelocationOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "move", "rename", "newName", "renamedUri", "modificationTime", "", "getModificationTime", "()Ljava/lang/Long;", "creationTime", "getCreationTime", "expo-file-system_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public abstract class FileSystemPath extends SharedObject {
    private UnifiedFileInterface fileAdapter;
    private Uri uri;

    public abstract void validateType();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileSystemPath(Uri uri) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.uri = uri;
    }

    public final Uri getUri() {
        return this.uri;
    }

    public final void setUri(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "<set-?>");
        this.uri = uri;
    }

    public final UnifiedFileInterface getFile() {
        Context reactContext;
        JavaFile assetFile;
        UnifiedFileInterface unifiedFileInterface = this.fileAdapter;
        if (Intrinsics.areEqual(unifiedFileInterface != null ? unifiedFileInterface.getUri() : null, this.uri)) {
            return unifiedFileInterface;
        }
        AppContext appContext = getAppContext();
        if (appContext == null || (reactContext = appContext.getReactContext()) == null) {
            throw new Exceptions.ReactContextLost();
        }
        if (FileSystemPathKt.isSAFUri(this.uri, reactContext)) {
            assetFile = new SAFDocumentFile(reactContext, this.uri);
        } else if (FileSystemPathKt.isContentUri(this.uri)) {
            assetFile = new ContentProviderFile(reactContext, this.uri);
        } else {
            assetFile = FileSystemPathKt.isAssetUri(this.uri) ? new AssetFile(reactContext, this.uri) : new JavaFile(this.uri);
        }
        this.fileAdapter = assetFile;
        return assetFile;
    }

    public final File getJavaFile() {
        if (FileSystemPathKt.isContentUri(this.uri)) {
            throw new Exception("This method cannot be used with content URIs: " + this.uri);
        }
        Object file = getFile();
        Intrinsics.checkNotNull(file, "null cannot be cast to non-null type java.io.File");
        return (File) file;
    }

    public final void delete() {
        validatePermission(FilePermissionService.Permission.WRITE);
        if (!getFile().exists()) {
            throw new UnableToDeleteException("uri '" + getFile().getUri() + "' does not exist");
        }
        if (getFile().isDirectory()) {
            if (getFile().deleteRecursively()) {
                return;
            }
            throw new UnableToDeleteException("failed to delete '" + getFile().getUri() + "'");
        }
        if (getFile().delete()) {
            return;
        }
        throw new UnableToDeleteException("failed to delete '" + getFile().getUri() + "'");
    }

    public final File getMoveOrCopyPath(FileSystemPath destination) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        if (destination instanceof FileSystemDirectory) {
            if (this instanceof FileSystemFile) {
                if (!((FileSystemDirectory) destination).getExists()) {
                    throw new DestinationDoesNotExistException();
                }
                return new File(destination.getJavaFile(), getJavaFile().getName());
            }
            if (((FileSystemDirectory) destination).getExists()) {
                return new File(destination.getJavaFile(), getJavaFile().getName());
            }
            File parentFile = destination.getJavaFile().getParentFile();
            if (parentFile == null || !parentFile.exists()) {
                throw new DestinationDoesNotExistException();
            }
            return destination.getJavaFile();
        }
        if (!(this instanceof FileSystemFile)) {
            throw new CopyOrMoveDirectoryToFileException();
        }
        File parentFile2 = destination.getJavaFile().getParentFile();
        if (parentFile2 == null || !parentFile2.exists()) {
            throw new DestinationDoesNotExistException();
        }
        return destination.getJavaFile();
    }

    public final void validatePermission(FilePermissionService.Permission permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        if (!checkPermission(permission)) {
            throw new InvalidPermissionException(permission);
        }
    }

    public final boolean checkPermission(FilePermissionService.Permission permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        if (FileSystemPathKt.isContentUri(this.uri) || FileSystemPathKt.isAssetUri(this.uri)) {
            return true;
        }
        String path = getJavaFile().getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        return checkPermissionForPath(path, permission);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
    
        if (r3 == null) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean checkPermissionForPath(java.lang.String r3, expo.modules.kotlin.services.FilePermissionService.Permission r4) {
        /*
            r2 = this;
            expo.modules.kotlin.AppContext r0 = r2.getAppContext()
            if (r0 == 0) goto L25
            expo.modules.kotlin.services.FilePermissionService r0 = r0.getFilePermission()
            if (r0 == 0) goto L25
            expo.modules.kotlin.AppContext r1 = r2.getAppContext()
            if (r1 == 0) goto L1f
            android.content.Context r1 = r1.getReactContext()
            if (r1 == 0) goto L1f
            java.util.EnumSet r3 = r0.getPathPermissions(r1, r3)
            if (r3 != 0) goto L2b
            goto L25
        L1f:
            expo.modules.kotlin.exception.Exceptions$ReactContextLost r3 = new expo.modules.kotlin.exception.Exceptions$ReactContextLost
            r3.<init>()
            throw r3
        L25:
            java.lang.Class<expo.modules.kotlin.services.FilePermissionService$Permission> r3 = expo.modules.kotlin.services.FilePermissionService.Permission.class
            java.util.EnumSet r3 = java.util.EnumSet.noneOf(r3)
        L2b:
            boolean r3 = r3.contains(r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: expo.modules.filesystem.FileSystemPath.checkPermissionForPath(java.lang.String, expo.modules.kotlin.services.FilePermissionService$Permission):boolean");
    }

    public final void validateCanCreate(CreateOptions options) {
        Intrinsics.checkNotNullParameter(options, "options");
        if (!options.getOverwrite() && getFile().exists()) {
            throw new UnableToCreateException("it already exists");
        }
    }

    public final Object copy(FileSystemPath fileSystemPath, RelocationOptions relocationOptions, Continuation<? super Unit> continuation) {
        validateType();
        fileSystemPath.validateType();
        validatePermission(FilePermissionService.Permission.READ);
        fileSystemPath.validatePermission(FilePermissionService.Permission.WRITE);
        Object withContext = BuildersKt.withContext(Dispatchers.getIO(), new FileSystemPath$copy$2(this, fileSystemPath, relocationOptions, null), continuation);
        return withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? withContext : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object move(expo.modules.filesystem.FileSystemPath r6, expo.modules.filesystem.RelocationOptions r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof expo.modules.filesystem.FileSystemPath$move$1
            if (r0 == 0) goto L14
            r0 = r8
            expo.modules.filesystem.FileSystemPath$move$1 r0 = (expo.modules.filesystem.FileSystemPath$move$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.label
            int r8 = r8 - r2
            r0.label = r8
            goto L19
        L14:
            expo.modules.filesystem.FileSystemPath$move$1 r0 = new expo.modules.filesystem.FileSystemPath$move$1
            r0.<init>(r5, r8)
        L19:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5c
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            kotlin.ResultKt.throwOnFailure(r8)
            r5.validateType()
            r6.validateType()
            expo.modules.kotlin.services.FilePermissionService$Permission r8 = expo.modules.kotlin.services.FilePermissionService.Permission.WRITE
            r5.validatePermission(r8)
            expo.modules.kotlin.services.FilePermissionService$Permission r8 = expo.modules.kotlin.services.FilePermissionService.Permission.WRITE
            r6.validatePermission(r8)
            kotlinx.coroutines.CoroutineDispatcher r8 = kotlinx.coroutines.Dispatchers.getIO()
            kotlin.coroutines.CoroutineContext r8 = (kotlin.coroutines.CoroutineContext) r8
            expo.modules.filesystem.FileSystemPath$move$finalUri$1 r2 = new expo.modules.filesystem.FileSystemPath$move$finalUri$1
            r4 = 0
            r2.<init>(r5, r6, r7, r4)
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            r0.label = r3
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r8, r2, r0)
            if (r8 != r1) goto L5c
            return r1
        L5c:
            android.net.Uri r8 = (android.net.Uri) r8
            r5.uri = r8
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: expo.modules.filesystem.FileSystemPath.move(expo.modules.filesystem.FileSystemPath, expo.modules.filesystem.RelocationOptions, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void rename(String newName) {
        Intrinsics.checkNotNullParameter(newName, "newName");
        validateType();
        validatePermission(FilePermissionService.Permission.WRITE);
        FileSystemPathKt.validateFileSystemChildName(newName);
        File parentFile = getJavaFile().getParentFile();
        if (parentFile == null) {
            throw new UnableToCreateException("parent directory does not exist");
        }
        String canonicalPath = parentFile.getCanonicalPath();
        File file = new File(parentFile, newName);
        File parentFile2 = file.getCanonicalFile().getParentFile();
        if (!Intrinsics.areEqual(parentFile2 != null ? parentFile2.getCanonicalPath() : null, canonicalPath)) {
            throw new UnableToCreateException("child path escapes parent directory");
        }
        if (Build.VERSION.SDK_INT >= 26) {
            Path path = getJavaFile().toPath();
            Intrinsics.checkNotNullExpressionValue(path, "toPath(...)");
            Path path2 = file.toPath();
            Intrinsics.checkNotNullExpressionValue(path2, "toPath(...)");
            Intrinsics.checkNotNullExpressionValue(Files.move(path, path2, (CopyOption[]) Arrays.copyOf(new CopyOption[0], 0)), "move(...)");
        } else {
            FilesKt.copyTo$default(getJavaFile(), file, false, 0, 6, null);
            Boolean.valueOf(getJavaFile().delete());
        }
        this.uri = renamedUri(newName);
    }

    private final Uri renamedUri(String newName) {
        String uri = this.uri.toString();
        Intrinsics.checkNotNullExpressionValue(uri, "toString(...)");
        String substring = uri.substring(0, StringsKt.lastIndexOf$default((CharSequence) StringsKt.trimEnd(uri, IOUtils.DIR_SEPARATOR_UNIX), IOUtils.DIR_SEPARATOR_UNIX, 0, false, 6, (Object) null) + 1);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        String uri2 = Uri.parse(substring).buildUpon().appendPath(newName).build().toString();
        Intrinsics.checkNotNullExpressionValue(uri2, "toString(...)");
        if (this instanceof FileSystemDirectory) {
            uri2 = uri2 + "/";
        }
        Uri parse = Uri.parse(uri2);
        Intrinsics.checkNotNullExpressionValue(parse, "parse(...)");
        return parse;
    }

    public final Long getModificationTime() {
        validateType();
        return getFile().lastModified();
    }

    public final Long getCreationTime() {
        return getFile().getCreationTime();
    }
}
