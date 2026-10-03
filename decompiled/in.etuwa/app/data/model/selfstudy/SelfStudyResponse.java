package in.etuwa.app.data.model.selfstudy;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelfStudyResponse.kt */
/* JADX INFO: loaded from: classes3.dex */
public final /* data */ class SelfStudyResponse {

    @SerializedName(Constants.IPC_BUNDLE_KEY_SEND_ERROR)
    @Expose
    private final String error;

    @SerializedName(FirebaseAnalytics.Event.LOGIN)
    @Expose
    private final boolean login;

    @SerializedName(alternate = {"assignments", "self_studies", Constants.ScionAnalytics.MessageType.DATA_MESSAGE}, value = "selfstudies")
    @Expose
    private final ArrayList<SelfStudy> selfStudies;

    @SerializedName("submit_by_link")
    @Expose
    private final Boolean submit_by_link;

    public SelfStudyResponse() {
        this(false, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SelfStudyResponse copy$default(SelfStudyResponse selfStudyResponse, boolean z, ArrayList arrayList, Boolean bool, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = selfStudyResponse.login;
        }
        if ((i & 2) != 0) {
            arrayList = selfStudyResponse.selfStudies;
        }
        if ((i & 4) != 0) {
            bool = selfStudyResponse.submit_by_link;
        }
        if ((i & 8) != 0) {
            str = selfStudyResponse.error;
        }
        return selfStudyResponse.copy(z, arrayList, bool, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getLogin() {
        return this.login;
    }

    public final ArrayList<SelfStudy> component2() {
        return this.selfStudies;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getSubmit_by_link() {
        return this.submit_by_link;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getError() {
        return this.error;
    }

    public final SelfStudyResponse copy(boolean login, ArrayList<SelfStudy> selfStudies, Boolean submit_by_link, String error) {
        Intrinsics.checkNotNullParameter(selfStudies, "selfStudies");
        return new SelfStudyResponse(login, selfStudies, submit_by_link, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelfStudyResponse)) {
            return false;
        }
        SelfStudyResponse selfStudyResponse = (SelfStudyResponse) other;
        return this.login == selfStudyResponse.login && Intrinsics.areEqual(this.selfStudies, selfStudyResponse.selfStudies) && Intrinsics.areEqual(this.submit_by_link, selfStudyResponse.submit_by_link) && Intrinsics.areEqual(this.error, selfStudyResponse.error);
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
        int iHashCode = ((r0 * 31) + this.selfStudies.hashCode()) * 31;
        Boolean bool = this.submit_by_link;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.error;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "SelfStudyResponse(login=" + this.login + ", selfStudies=" + this.selfStudies + ", submit_by_link=" + this.submit_by_link + ", error=" + this.error + ")";
    }

    public SelfStudyResponse(boolean z, ArrayList<SelfStudy> selfStudies, Boolean bool, String str) {
        Intrinsics.checkNotNullParameter(selfStudies, "selfStudies");
        this.login = z;
        this.selfStudies = selfStudies;
        this.submit_by_link = bool;
        this.error = str;
    }

    public final boolean getLogin() {
        return this.login;
    }

    public /* synthetic */ SelfStudyResponse(boolean z, ArrayList arrayList, Boolean bool, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? new ArrayList() : arrayList, (i & 4) != 0 ? false : bool, (i & 8) != 0 ? "" : str);
    }

    public final ArrayList<SelfStudy> getSelfStudies() {
        return this.selfStudies;
    }

    public final Boolean getSubmit_by_link() {
        return this.submit_by_link;
    }

    public final String getError() {
        return this.error;
    }
}