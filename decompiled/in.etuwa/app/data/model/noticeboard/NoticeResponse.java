package in.etuwa.app.data.model.noticeboard;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NoticeResponse.kt */
/* JADX INFO: loaded from: classes3.dex */
public final /* data */ class NoticeResponse {
    private final String _etag;

    @SerializedName(Constants.IPC_BUNDLE_KEY_SEND_ERROR)
    @Expose
    private final String error;

    @SerializedName(FirebaseAnalytics.Event.LOGIN)
    @Expose
    private final boolean login;

    @SerializedName("notice")
    @Expose
    private final ArrayList<Notice> notice;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NoticeResponse copy$default(NoticeResponse noticeResponse, boolean z, ArrayList arrayList, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = noticeResponse.login;
        }
        if ((i & 2) != 0) {
            arrayList = noticeResponse.notice;
        }
        if ((i & 4) != 0) {
            str = noticeResponse.error;
        }
        if ((i & 8) != 0) {
            str2 = noticeResponse._etag;
        }
        return noticeResponse.copy(z, arrayList, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getLogin() {
        return this.login;
    }

    public final ArrayList<Notice> component2() {
        return this.notice;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String get_etag() {
        return this._etag;
    }

    public final NoticeResponse copy(boolean login, ArrayList<Notice> notice, String error, String _etag) {
        Intrinsics.checkNotNullParameter(notice, "notice");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(_etag, "_etag");
        return new NoticeResponse(login, notice, error, _etag);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NoticeResponse)) {
            return false;
        }
        NoticeResponse noticeResponse = (NoticeResponse) other;
        return this.login == noticeResponse.login && Intrinsics.areEqual(this.notice, noticeResponse.notice) && Intrinsics.areEqual(this.error, noticeResponse.error) && Intrinsics.areEqual(this._etag, noticeResponse._etag);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public int hashCode() {
        boolean z = this.login;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        return (((((r0 * 31) + this.notice.hashCode()) * 31) + this.error.hashCode()) * 31) + this._etag.hashCode();
    }

    public String toString() {
        return "NoticeResponse(login=" + this.login + ", notice=" + this.notice + ", error=" + this.error + ", _etag=" + this._etag + ")";
    }

    public NoticeResponse(boolean z, ArrayList<Notice> notice, String error, String _etag) {
        Intrinsics.checkNotNullParameter(notice, "notice");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(_etag, "_etag");
        this.login = z;
        this.notice = notice;
        this.error = error;
        this._etag = _etag;
    }

    public final boolean getLogin() {
        return this.login;
    }

    public final ArrayList<Notice> getNotice() {
        return this.notice;
    }

    public final String getError() {
        return this.error;
    }

    public final String get_etag() {
        return this._etag;
    }
}