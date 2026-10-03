package in.etuwa.app.data.model.feearts.payment;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeeArts.kt */
/* JADX INFO: loaded from: classes3.dex */
public final /* data */ class FeeArts {
    private final String amount;
    private final int balance;
    private final String fee_head_id;
    private final String feegroup_id;
    private final String feetype_id;
    private final String installment_id;
    private final String name;
    private final int paid;
    private final int payable;
    private final int scholarship;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getInstallment_id() {
        return this.installment_id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getScholarship() {
        return this.scholarship;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getPaid() {
        return this.paid;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getBalance() {
        return this.balance;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getPayable() {
        return this.payable;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getFee_head_id() {
        return this.fee_head_id;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getFeetype_id() {
        return this.feetype_id;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getFeegroup_id() {
        return this.feegroup_id;
    }

    public final FeeArts copy(String name, String amount, int scholarship, int paid, int balance, int payable, String fee_head_id, String feetype_id, String feegroup_id, String installment_id) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(fee_head_id, "fee_head_id");
        Intrinsics.checkNotNullParameter(feetype_id, "feetype_id");
        Intrinsics.checkNotNullParameter(feegroup_id, "feegroup_id");
        Intrinsics.checkNotNullParameter(installment_id, "installment_id");
        return new FeeArts(name, amount, scholarship, paid, balance, payable, fee_head_id, feetype_id, feegroup_id, installment_id);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeeArts)) {
            return false;
        }
        FeeArts feeArts = (FeeArts) other;
        return Intrinsics.areEqual(this.name, feeArts.name) && Intrinsics.areEqual(this.amount, feeArts.amount) && this.scholarship == feeArts.scholarship && this.paid == feeArts.paid && this.balance == feeArts.balance && this.payable == feeArts.payable && Intrinsics.areEqual(this.fee_head_id, feeArts.fee_head_id) && Intrinsics.areEqual(this.feetype_id, feeArts.feetype_id) && Intrinsics.areEqual(this.feegroup_id, feeArts.feegroup_id) && Intrinsics.areEqual(this.installment_id, feeArts.installment_id);
    }

    public int hashCode() {
        return (((((((((((((((((this.name.hashCode() * 31) + this.amount.hashCode()) * 31) + this.scholarship) * 31) + this.paid) * 31) + this.balance) * 31) + this.payable) * 31) + this.fee_head_id.hashCode()) * 31) + this.feetype_id.hashCode()) * 31) + this.feegroup_id.hashCode()) * 31) + this.installment_id.hashCode();
    }

    public String toString() {
        return "FeeArts(name=" + this.name + ", amount=" + this.amount + ", scholarship=" + this.scholarship + ", paid=" + this.paid + ", balance=" + this.balance + ", payable=" + this.payable + ", fee_head_id=" + this.fee_head_id + ", feetype_id=" + this.feetype_id + ", feegroup_id=" + this.feegroup_id + ", installment_id=" + this.installment_id + ")";
    }

    public FeeArts(String name, String amount, int i, int i2, int i3, int i4, String fee_head_id, String feetype_id, String feegroup_id, String installment_id) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(fee_head_id, "fee_head_id");
        Intrinsics.checkNotNullParameter(feetype_id, "feetype_id");
        Intrinsics.checkNotNullParameter(feegroup_id, "feegroup_id");
        Intrinsics.checkNotNullParameter(installment_id, "installment_id");
        this.name = name;
        this.amount = amount;
        this.scholarship = i;
        this.paid = i2;
        this.balance = i3;
        this.payable = i4;
        this.fee_head_id = fee_head_id;
        this.feetype_id = feetype_id;
        this.feegroup_id = feegroup_id;
        this.installment_id = installment_id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getAmount() {
        return this.amount;
    }

    public final int getScholarship() {
        return this.scholarship;
    }

    public final int getPaid() {
        return this.paid;
    }

    public final int getBalance() {
        return this.balance;
    }

    public final int getPayable() {
        return this.payable;
    }

    public final String getFee_head_id() {
        return this.fee_head_id;
    }

    public final String getFeetype_id() {
        return this.feetype_id;
    }

    public final String getFeegroup_id() {
        return this.feegroup_id;
    }

    public final String getInstallment_id() {
        return this.installment_id;
    }
}