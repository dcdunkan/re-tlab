package in.etuwa.app.data.model.fee;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import in.etuwa.app.ui.feenewengineer.payment.feeconfirmdialog.FeeConfirmDialogKt;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeeResponse.kt */
/* JADX INFO: loaded from: classes3.dex */
public final /* data */ class FeeResponse {

    @SerializedName("balance")
    @Expose
    private final String balance;

    @SerializedName("date")
    @Expose
    private final String date;

    @SerializedName("fee_groups")
    @Expose
    private final ArrayList<FeeGroups> feeGroups;

    @SerializedName(FirebaseAnalytics.Event.LOGIN)
    @Expose
    private final boolean login;

    @SerializedName("message")
    @Expose
    private final String message;

    @SerializedName("paid")
    @Expose
    private final String paid;

    @SerializedName("student_id")
    private final String studentId;

    @SerializedName("success")
    @Expose
    private final boolean success;

    @SerializedName(FeeConfirmDialogKt.ARG_TOTAL)
    @Expose
    private final String total;

    @SerializedName("url")
    private final String url;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getLogin() {
        return this.login;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    public final ArrayList<FeeGroups> component3() {
        return this.feeGroups;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTotal() {
        return this.total;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPaid() {
        return this.paid;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getBalance() {
        return this.balance;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDate() {
        return this.date;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getStudentId() {
        return this.studentId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public final FeeResponse copy(boolean login, boolean success, ArrayList<FeeGroups> feeGroups, String total, String paid, String balance, String date, String studentId, String url, String message) {
        Intrinsics.checkNotNullParameter(feeGroups, "feeGroups");
        Intrinsics.checkNotNullParameter(total, "total");
        Intrinsics.checkNotNullParameter(paid, "paid");
        Intrinsics.checkNotNullParameter(balance, "balance");
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(studentId, "studentId");
        Intrinsics.checkNotNullParameter(message, "message");
        return new FeeResponse(login, success, feeGroups, total, paid, balance, date, studentId, url, message);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeeResponse)) {
            return false;
        }
        FeeResponse feeResponse = (FeeResponse) other;
        return this.login == feeResponse.login && this.success == feeResponse.success && Intrinsics.areEqual(this.feeGroups, feeResponse.feeGroups) && Intrinsics.areEqual(this.total, feeResponse.total) && Intrinsics.areEqual(this.paid, feeResponse.paid) && Intrinsics.areEqual(this.balance, feeResponse.balance) && Intrinsics.areEqual(this.date, feeResponse.date) && Intrinsics.areEqual(this.studentId, feeResponse.studentId) && Intrinsics.areEqual(this.url, feeResponse.url) && Intrinsics.areEqual(this.message, feeResponse.message);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v20 */
    public int hashCode() {
        boolean z = this.login;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        boolean z2 = this.success;
        int iHashCode = (((((((((((((i + (z2 ? 1 : z2)) * 31) + this.feeGroups.hashCode()) * 31) + this.total.hashCode()) * 31) + this.paid.hashCode()) * 31) + this.balance.hashCode()) * 31) + this.date.hashCode()) * 31) + this.studentId.hashCode()) * 31;
        String str = this.url;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.message.hashCode();
    }

    public String toString() {
        return "FeeResponse(login=" + this.login + ", success=" + this.success + ", feeGroups=" + this.feeGroups + ", total=" + this.total + ", paid=" + this.paid + ", balance=" + this.balance + ", date=" + this.date + ", studentId=" + this.studentId + ", url=" + this.url + ", message=" + this.message + ")";
    }

    public FeeResponse(boolean z, boolean z2, ArrayList<FeeGroups> feeGroups, String total, String paid, String balance, String date, String studentId, String str, String message) {
        Intrinsics.checkNotNullParameter(feeGroups, "feeGroups");
        Intrinsics.checkNotNullParameter(total, "total");
        Intrinsics.checkNotNullParameter(paid, "paid");
        Intrinsics.checkNotNullParameter(balance, "balance");
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(studentId, "studentId");
        Intrinsics.checkNotNullParameter(message, "message");
        this.login = z;
        this.success = z2;
        this.feeGroups = feeGroups;
        this.total = total;
        this.paid = paid;
        this.balance = balance;
        this.date = date;
        this.studentId = studentId;
        this.url = str;
        this.message = message;
    }

    public final boolean getLogin() {
        return this.login;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final ArrayList<FeeGroups> getFeeGroups() {
        return this.feeGroups;
    }

    public final String getTotal() {
        return this.total;
    }

    public final String getPaid() {
        return this.paid;
    }

    public final String getBalance() {
        return this.balance;
    }

    public final String getDate() {
        return this.date;
    }

    public final String getStudentId() {
        return this.studentId;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getMessage() {
        return this.message;
    }
}