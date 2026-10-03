package in.etuwa.app.helper;

import android.app.DownloadManager;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.util.Log;
import android.webkit.MimeTypeMap;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import com.google.firebase.crashlytics.buildtools.reloc.org.apache.http.protocol.HTTP;
import com.google.firebase.sessions.settings.RemoteSettings;
import java.io.File;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DownloadManagerHelper.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class DownloadManagerHelper {
    private final Context context;
    private final Regex re;

    public DownloadManagerHelper(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.re = new Regex("[^A-Za-z0-9.]");
    }

    public final Context getContext() {
        return this.context;
    }

    public final Regex getRe() {
        return this.re;
    }

    public final long startDownloading(String path, String url) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            String strReplace = this.re.replace(StringsKt.substringAfterLast$default(url, RemoteSettings.FORWARD_SLASH_STRING, (String) null, 2, (Object) null), "");
            Object systemService = this.context.getSystemService("download");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.DownloadManager");
            DownloadManager downloadManager = (DownloadManager) systemService;
            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(url));
            if (Build.VERSION.SDK_INT >= 29) {
                request.setTitle(strReplace).setDestinationInExternalFilesDir(this.context, null, Environment.DIRECTORY_DOWNLOADS + path + strReplace).setNotificationVisibility(1);
            } else {
                request.setTitle(strReplace).setDestinationInExternalPublicDir(path, strReplace).setNotificationVisibility(1);
            }
            return downloadManager.enqueue(request);
        } catch (Exception unused) {
            return 0L;
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:49:0x0109  */
    /* JADX WARN: Code duplicated, block: B:61:0x012d  */
    /* JADX WARN: Code duplicated, block: B:69:0x0145  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void openFile(String title, String path) {
        File file;
        Uri uriFromFile;
        String str;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(path, "path");
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                file = new File(this.context.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS), path + title);
            } else {
                file = new File(Environment.getExternalStorageDirectory().getAbsolutePath() + path, title);
            }
            if (!file.exists()) {
                Toast.makeText(this.context, "File not found", 0).show();
                return;
            }
            if (Build.VERSION.SDK_INT >= 24) {
                Context context = this.context;
                uriFromFile = FileProvider.getUriForFile(context, context.getPackageName() + ".fileprovider", file);
                Intrinsics.checkNotNullExpressionValue(uriFromFile, "{\n                FilePr…\", newFile)\n            }");
            } else {
                uriFromFile = Uri.fromFile(file);
                Intrinsics.checkNotNullExpressionValue(uriFromFile, "{\n                Uri.fr…le(newFile)\n            }");
            }
            String lowerCase = FilesKt.getExtension(file).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(lowerCase);
            String str2 = mimeTypeFromExtension;
            if (str2 == null || str2.length() == 0) {
                switch (lowerCase.hashCode()) {
                    case 99640:
                        if (lowerCase.equals("doc")) {
                            str = "application/msword";
                        }
                        break;
                    case 102340:
                        str = !lowerCase.equals("gif") ? "*/*" : "image/gif";
                        break;
                    case 105441:
                        if (lowerCase.equals("jpg")) {
                            str = "image/jpeg";
                        }
                        break;
                    case 110834:
                        if (lowerCase.equals("pdf")) {
                            str = "application/pdf";
                        }
                        break;
                    case 111145:
                        if (lowerCase.equals("png")) {
                            str = "image/png";
                        }
                        break;
                    case 111220:
                        if (lowerCase.equals("ppt")) {
                            str = "application/vnd.ms-powerpoint";
                        }
                        break;
                    case 115312:
                        if (lowerCase.equals("txt")) {
                            str = HTTP.PLAIN_TEXT_TYPE;
                        }
                        break;
                    case 118783:
                        if (lowerCase.equals("xls")) {
                            str = "application/vnd.ms-excel";
                        }
                        break;
                    case 3088960:
                        if (lowerCase.equals("docx")) {
                            str = "application/msword";
                        }
                        break;
                    case 3268712:
                        if (lowerCase.equals("jpeg")) {
                            str = "image/jpeg";
                        }
                        break;
                    case 3447940:
                        if (lowerCase.equals("pptx")) {
                            str = "application/vnd.ms-powerpoint";
                        }
                        break;
                    case 3682393:
                        if (lowerCase.equals("xlsx")) {
                            str = "application/vnd.ms-excel";
                        }
                        break;
                    default:
                        break;
                }
                mimeTypeFromExtension = str;
            }
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setDataAndType(uriFromFile, mimeTypeFromExtension);
            intent.addFlags(1);
            intent.addFlags(67108864);
            intent.addFlags(268435456);
            Intent intentCreateChooser = Intent.createChooser(intent, "Open with");
            intentCreateChooser.addFlags(1);
            intentCreateChooser.addFlags(268435456);
            try {
                this.context.startActivity(intentCreateChooser);
            } catch (ActivityNotFoundException unused) {
                Toast.makeText(this.context, "No app found to open this file", 0).show();
            }
        } catch (Exception e) {
            Log.e("OpenFile", "Error: " + e.getMessage(), e);
            Toast.makeText(this.context, "Error opening file", 0).show();
        }
    }
}