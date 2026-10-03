package in.etuwa.app.data.model.feeengineer.payment;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeeEngineer.kt */
/* JADX INFO: loaded from: classes3.dex */
public final /* data */ class FeeEngineer {
    private final String installment_id;
    private final String installment_name;
    private final ArrayList<FeeEngineerInstallment> installments;

    public FeeEngineer() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FeeEngineer copy$default(FeeEngineer feeEngineer, String str, String str2, ArrayList arrayList, int i, Object obj) {
        if ((i & 1) != 0) {
            str = feeEngineer.installment_id;
        }
        if ((i & 2) != 0) {
            str2 = feeEngineer.installment_name;
        }
        if ((i & 4) != 0) {
            arrayList = feeEngineer.installments;
        }
        return feeEngineer.copy(str, str2, arrayList);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getInstallment_id() {
        return this.installment_id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getInstallment_name() {
        return this.installment_name;
    }

    public final ArrayList<FeeEngineerInstallment> component3() {
        return this.installments;
    }

    public final FeeEngineer copy(String installment_id, String installment_name, ArrayList<FeeEngineerInstallment> installments) {
        return new FeeEngineer(installment_id, installment_name, installments);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeeEngineer)) {
            return false;
        }
        FeeEngineer feeEngineer = (FeeEngineer) other;
        return Intrinsics.areEqual(this.installment_id, feeEngineer.installment_id) && Intrinsics.areEqual(this.installment_name, feeEngineer.installment_name) && Intrinsics.areEqual(this.installments, feeEngineer.installments);
    }

    public int hashCode() {
        String str = this.installment_id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.installment_name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ArrayList<FeeEngineerInstallment> arrayList = this.installments;
        return iHashCode2 + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public String toString() {
        return "FeeEngineer(installment_id=" + this.installment_id + ", installment_name=" + this.installment_name + ", installments=" + this.installments + ")";
    }

    public FeeEngineer(String str, String str2, ArrayList<FeeEngineerInstallment> arrayList) {
        this.installment_id = str;
        this.installment_name = str2;
        this.installments = arrayList;
    }

    public final String getInstallment_id() {
        return this.installment_id;
    }

    public final String getInstallment_name() {
        return this.installment_name;
    }

    public /* synthetic */ FeeEngineer(String str, String str2, ArrayList arrayList, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? new ArrayList() : arrayList);
    }

    public final ArrayList<FeeEngineerInstallment> getInstallments() {
        return this.installments;
    }
}