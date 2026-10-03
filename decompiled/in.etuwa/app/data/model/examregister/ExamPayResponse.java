package in.etuwa.app.data.model.examregister;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import com.google.gson.annotations.SerializedName;
import in.etuwa.app.ui.examregistration.examsubjects.disclaimer.ExamDisclaimerDialogKt;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExamPayResponse.kt */
/* JADX INFO: loaded from: classes3.dex */
public final /* data */ class ExamPayResponse {

    @SerializedName(ExamDisclaimerDialogKt.ARG_DISCLAIMER_TEXT)
    private final String disclaimer_text;

    @SerializedName(Constants.IPC_BUNDLE_KEY_SEND_ERROR)
    private final String error;

    @SerializedName("exam")
    private final ArrayList<ExamPay> exam;

    @SerializedName("is_disclaimer")
    private final Boolean is_disclaimer;

    @SerializedName("is_registered")
    private final boolean is_registered;

    @SerializedName(FirebaseAnalytics.Event.LOGIN)
    private final boolean login;

    @SerializedName("url")
    private final String url;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ExamPayResponse copy$default(ExamPayResponse examPayResponse, boolean z, boolean z2, String str, String str2, ArrayList arrayList, Boolean bool, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = examPayResponse.login;
        }
        if ((i & 2) != 0) {
            z2 = examPayResponse.is_registered;
        }
        boolean z3 = z2;
        if ((i & 4) != 0) {
            str = examPayResponse.error;
        }
        String str4 = str;
        if ((i & 8) != 0) {
            str2 = examPayResponse.url;
        }
        String str5 = str2;
        if ((i & 16) != 0) {
            arrayList = examPayResponse.exam;
        }
        ArrayList arrayList2 = arrayList;
        if ((i & 32) != 0) {
            bool = examPayResponse.is_disclaimer;
        }
        Boolean bool2 = bool;
        if ((i & 64) != 0) {
            str3 = examPayResponse.disclaimer_text;
        }
        return examPayResponse.copy(z, z3, str4, str5, arrayList2, bool2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getLogin() {
        return this.login;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIs_registered() {
        return this.is_registered;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public final ArrayList<ExamPay> component5() {
        return this.exam;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getIs_disclaimer() {
        return this.is_disclaimer;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDisclaimer_text() {
        return this.disclaimer_text;
    }

    public final ExamPayResponse copy(boolean login, boolean is_registered, String error, String url, ArrayList<ExamPay> exam, Boolean is_disclaimer, String disclaimer_text) {
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(url, "url");
        return new ExamPayResponse(login, is_registered, error, url, exam, is_disclaimer, disclaimer_text);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExamPayResponse)) {
            return false;
        }
        ExamPayResponse examPayResponse = (ExamPayResponse) other;
        return this.login == examPayResponse.login && this.is_registered == examPayResponse.is_registered && Intrinsics.areEqual(this.error, examPayResponse.error) && Intrinsics.areEqual(this.url, examPayResponse.url) && Intrinsics.areEqual(this.exam, examPayResponse.exam) && Intrinsics.areEqual(this.is_disclaimer, examPayResponse.is_disclaimer) && Intrinsics.areEqual(this.disclaimer_text, examPayResponse.disclaimer_text);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v15 */
    public int hashCode() {
        boolean z = this.login;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        boolean z2 = this.is_registered;
        int iHashCode = (((((i + (z2 ? 1 : z2)) * 31) + this.error.hashCode()) * 31) + this.url.hashCode()) * 31;
        ArrayList<ExamPay> arrayList = this.exam;
        int iHashCode2 = (iHashCode + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        Boolean bool = this.is_disclaimer;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.disclaimer_text;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "ExamPayResponse(login=" + this.login + ", is_registered=" + this.is_registered + ", error=" + this.error + ", url=" + this.url + ", exam=" + this.exam + ", is_disclaimer=" + this.is_disclaimer + ", disclaimer_text=" + this.disclaimer_text + ")";
    }

    public ExamPayResponse(boolean z, boolean z2, String error, String url, ArrayList<ExamPay> arrayList, Boolean bool, String str) {
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(url, "url");
        this.login = z;
        this.is_registered = z2;
        this.error = error;
        this.url = url;
        this.exam = arrayList;
        this.is_disclaimer = bool;
        this.disclaimer_text = str;
    }

    public final boolean getLogin() {
        return this.login;
    }

    public final boolean is_registered() {
        return this.is_registered;
    }

    public final String getError() {
        return this.error;
    }

    public final String getUrl() {
        return this.url;
    }

    public final ArrayList<ExamPay> getExam() {
        return this.exam;
    }

    public /* synthetic */ ExamPayResponse(boolean z, boolean z2, String str, String str2, ArrayList arrayList, Boolean bool, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, z2, str, str2, (i & 16) != 0 ? null : arrayList, (i & 32) != 0 ? false : bool, (i & 64) != 0 ? null : str3);
    }

    public final Boolean is_disclaimer() {
        return this.is_disclaimer;
    }

    public final String getDisclaimer_text() {
        return this.disclaimer_text;
    }
}
