package in.etuwa.app.data.model.feeengineer.payment;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeeEngineerInstallment.kt */
/* JADX INFO: loaded from: classes3.dex */
public final /* data */ class FeeEngineerInstallment {
    private String balance;
    private final String discount;
    private final String feehead;
    private final String feeheadgroup_id;
    private final String fees;
    private final String paid;
    private final String payable;
    private final String scholarship;

    public FeeEngineerInstallment() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFeehead() {
        return this.feehead;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFees() {
        return this.fees;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getScholarship() {
        return this.scholarship;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDiscount() {
        return this.discount;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPayable() {
        return this.payable;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPaid() {
        return this.paid;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getBalance() {
        return this.balance;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getFeeheadgroup_id() {
        return this.feeheadgroup_id;
    }

    public final FeeEngineerInstallment copy(String feehead, String fees, String scholarship, String discount, String payable, String paid, String balance, String feeheadgroup_id) {
        return new FeeEngineerInstallment(feehead, fees, scholarship, discount, payable, paid, balance, feeheadgroup_id);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeeEngineerInstallment)) {
            return false;
        }
        FeeEngineerInstallment feeEngineerInstallment = (FeeEngineerInstallment) other;
        return Intrinsics.areEqual(this.feehead, feeEngineerInstallment.feehead) && Intrinsics.areEqual(this.fees, feeEngineerInstallment.fees) && Intrinsics.areEqual(this.scholarship, feeEngineerInstallment.scholarship) && Intrinsics.areEqual(this.discount, feeEngineerInstallment.discount) && Intrinsics.areEqual(this.payable, feeEngineerInstallment.payable) && Intrinsics.areEqual(this.paid, feeEngineerInstallment.paid) && Intrinsics.areEqual(this.balance, feeEngineerInstallment.balance) && Intrinsics.areEqual(this.feeheadgroup_id, feeEngineerInstallment.feeheadgroup_id);
    }

    public int hashCode() {
        String str = this.feehead;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.fees;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.scholarship;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.discount;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.payable;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.paid;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.balance;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.feeheadgroup_id;
        return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
    }

    public String toString() {
        return "FeeEngineerInstallment(feehead=" + this.feehead + ", fees=" + this.fees + ", scholarship=" + this.scholarship + ", discount=" + this.discount + ", payable=" + this.payable + ", paid=" + this.paid + ", balance=" + this.balance + ", feeheadgroup_id=" + this.feeheadgroup_id + ")";
    }

    public FeeEngineerInstallment(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.feehead = str;
        this.fees = str2;
        this.scholarship = str3;
        this.discount = str4;
        this.payable = str5;
        this.paid = str6;
        this.balance = str7;
        this.feeheadgroup_id = str8;
    }

    public /* synthetic */ FeeEngineerInstallment(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7, (i & 128) == 0 ? str8 : null);
    }

    public final String getFeehead() {
        return this.feehead;
    }

    public final String getFees() {
        return this.fees;
    }

    public final String getScholarship() {
        return this.scholarship;
    }

    public final String getDiscount() {
        return this.discount;
    }

    public final String getPayable() {
        return this.payable;
    }

    public final String getPaid() {
        return this.paid;
    }

    public final String getBalance() {
        return this.balance;
    }

    public final void setBalance(String str) {
        this.balance = str;
    }

    public final String getFeeheadgroup_id() {
        return this.feeheadgroup_id;
    }
}