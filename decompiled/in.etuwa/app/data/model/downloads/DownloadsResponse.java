package in.etuwa.app.data.model.downloads;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DownloadsResponse.kt */
/* JADX INFO: loaded from: classes3.dex */
public final /* data */ class DownloadsResponse {

    @SerializedName("downloads")
    private final ArrayList<DownloadItem> downloads;

    @SerializedName(FirebaseAnalytics.Event.LOGIN)
    private final Boolean login;

    public DownloadsResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DownloadsResponse copy$default(DownloadsResponse downloadsResponse, Boolean bool, ArrayList arrayList, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = downloadsResponse.login;
        }
        if ((i & 2) != 0) {
            arrayList = downloadsResponse.downloads;
        }
        return downloadsResponse.copy(bool, arrayList);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getLogin() {
        return this.login;
    }

    public final ArrayList<DownloadItem> component2() {
        return this.downloads;
    }

    public final DownloadsResponse copy(Boolean login, ArrayList<DownloadItem> downloads) {
        return new DownloadsResponse(login, downloads);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DownloadsResponse)) {
            return false;
        }
        DownloadsResponse downloadsResponse = (DownloadsResponse) other;
        return Intrinsics.areEqual(this.login, downloadsResponse.login) && Intrinsics.areEqual(this.downloads, downloadsResponse.downloads);
    }

    public int hashCode() {
        Boolean bool = this.login;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        ArrayList<DownloadItem> arrayList = this.downloads;
        return iHashCode + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public String toString() {
        return "DownloadsResponse(login=" + this.login + ", downloads=" + this.downloads + ")";
    }

    public DownloadsResponse(Boolean bool, ArrayList<DownloadItem> arrayList) {
        this.login = bool;
        this.downloads = arrayList;
    }

    public /* synthetic */ DownloadsResponse(Boolean bool, ArrayList arrayList, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : arrayList);
    }

    public final Boolean getLogin() {
        return this.login;
    }

    public final ArrayList<DownloadItem> getDownloads() {
        return this.downloads;
    }
}