package in.etuwa.app.ui.fees;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.itextpdf.styledxmlparser.css.CommonCssConstants;
import in.etuwa.app.R;
import in.etuwa.app.data.model.feeengineer.payment.FeeEngineer;
import in.etuwa.app.data.model.feeengineer.payment.FeeEngineerInstallment;
import in.etuwa.app.helper.EmptyViewHolder;
import in.etuwa.app.ui.base.BaseViewHolder;
import in.etuwa.app.ui.feenewengineer.payment.feeconfirmdialog.FeeConfirmDialogKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: FeesMainEngineerAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class FeesMainEngineerAdapter extends RecyclerView.Adapter<BaseViewHolder> {
    private Context context;
    private CallBack listener;
    private double total;
    private final ArrayList<FeeEngineer> list = new ArrayList<>();
    private List<String> selected = new ArrayList();
    private List<String> selectedTotal = new ArrayList();
    private List<String> deatilPosition = new ArrayList();

    /* JADX INFO: compiled from: FeesMainEngineerAdapter.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J$\u0010\u0006\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH&¨\u0006\u000b"}, d2 = {"Lin/etuwa/app/ui/fees/FeesMainEngineerAdapter$CallBack;", "", "selectedIds", "", CommonCssConstants.POSITION, "", "updateSelected", "sel", "", "", FeeConfirmDialogKt.ARG_TOTAL, "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface CallBack {
        void selectedIds(int position);

        void updateSelected(List<String> sel, List<String> total);
    }

    public final List<String> getSelected() {
        return this.selected;
    }

    public final void setSelected(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.selected = list;
    }

    public final List<String> getSelectedTotal() {
        return this.selectedTotal;
    }

    public final void setSelectedTotal(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.selectedTotal = list;
    }

    public final double getTotal() {
        return this.total;
    }

    public final void setTotal(double d) {
        this.total = d;
    }

    public final List<String> getDeatilPosition() {
        return this.deatilPosition;
    }

    public final void setDeatilPosition(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.deatilPosition = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public BaseViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 0) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_empty_view, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "from(parent.context).inf…mpty_view, parent, false)");
            return new EmptyViewHolder(viewInflate);
        }
        if (viewType == 1) {
            View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.row_fee_engineer, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate2, "from(parent.context)\n   …_engineer, parent, false)");
            return new ViewHolder(this, viewInflate2);
        }
        View viewInflate3 = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_empty_view, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate3, "from(parent.context).inf…  false\n                )");
        return new EmptyViewHolder(viewInflate3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.list.size() > 0) {
            return this.list.size();
        }
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return !this.list.isEmpty() ? 1 : 0;
    }

    /* JADX INFO: compiled from: FeesMainEngineerAdapter.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\r\u001a\u00020\u000eH\u0014J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \u0007*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \u0007*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \u0007*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \u0007*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lin/etuwa/app/ui/fees/FeesMainEngineerAdapter$ViewHolder;", "Lin/etuwa/app/ui/base/BaseViewHolder;", "itemView", "Landroid/view/View;", "(Lin/etuwa/app/ui/fees/FeesMainEngineerAdapter;Landroid/view/View;)V", "checkBox", "Landroid/widget/CheckBox;", "kotlin.jvm.PlatformType", "detailBtn", "Landroid/widget/TextView;", "feeAmount", "feeBalance", "feeHead", "clear", "", "onBind", CommonCssConstants.POSITION, "", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class ViewHolder extends BaseViewHolder {
        private final CheckBox checkBox;
        private final TextView detailBtn;
        private final TextView feeAmount;
        private final TextView feeBalance;
        private final TextView feeHead;
        final /* synthetic */ FeesMainEngineerAdapter this$0;

        @Override // in.etuwa.app.ui.base.BaseViewHolder
        protected void clear() {
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(FeesMainEngineerAdapter feesMainEngineerAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = feesMainEngineerAdapter;
            this.feeHead = (TextView) itemView.findViewById(R.id.fee_engnr_head);
            this.feeAmount = (TextView) itemView.findViewById(R.id.fee_engnr_amt);
            this.checkBox = (CheckBox) itemView.findViewById(R.id.fee_engnr_check_box);
            this.feeBalance = (TextView) itemView.findViewById(R.id.fee_engnr_balance);
            this.detailBtn = (TextView) itemView.findViewById(R.id.engineer_detail_btn);
        }

        @Override // in.etuwa.app.ui.base.BaseViewHolder
        public void onBind(final int position) {
            Double doubleOrNull;
            Double doubleOrNull2;
            Double doubleOrNull3;
            Double doubleOrNull4;
            Double doubleOrNull5;
            super.onBind(position);
            try {
                Object obj = this.this$0.list.get(position);
                Intrinsics.checkNotNullExpressionValue(obj, "list[position]");
                FeeEngineer feeEngineer = (FeeEngineer) obj;
                this.feeHead.setText(feeEngineer.getInstallment_name());
                final Ref.DoubleRef doubleRef = new Ref.DoubleRef();
                this.this$0.getDeatilPosition().add(position, "notClicked");
                this.this$0.getSelected().add(position, "false");
                this.this$0.getSelectedTotal().add(position, "0.00");
                ArrayList<FeeEngineerInstallment> installments = feeEngineer.getInstallments();
                if (installments == null) {
                    installments = CollectionsKt.emptyList();
                }
                int i = 0;
                boolean z = !installments.isEmpty();
                this.feeHead.setVisibility(z ? 0 : 8);
                this.feeAmount.setVisibility(z ? 0 : 8);
                this.checkBox.setVisibility(z ? 0 : 8);
                this.feeBalance.setVisibility(z ? 0 : 8);
                this.detailBtn.setVisibility(z ? 0 : 8);
                int size = installments.size();
                double d = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                double d2 = 0.0d;
                while (i < size) {
                    FeeEngineerInstallment feeEngineerInstallment = (FeeEngineerInstallment) installments.get(i);
                    String balance = feeEngineerInstallment.getBalance();
                    double dDoubleValue = (balance == null || (doubleOrNull5 = StringsKt.toDoubleOrNull(balance)) == null) ? d : doubleOrNull5.doubleValue();
                    String fees = feeEngineerInstallment.getFees();
                    double dDoubleValue2 = (fees == null || (doubleOrNull4 = StringsKt.toDoubleOrNull(fees)) == null) ? d : doubleOrNull4.doubleValue();
                    String paid = feeEngineerInstallment.getPaid();
                    if (paid != null && (doubleOrNull3 = StringsKt.toDoubleOrNull(paid)) != null) {
                        doubleOrNull3.doubleValue();
                    }
                    String scholarship = feeEngineerInstallment.getScholarship();
                    if (scholarship != null && (doubleOrNull2 = StringsKt.toDoubleOrNull(scholarship)) != null) {
                        doubleOrNull2.doubleValue();
                    }
                    String discount = feeEngineerInstallment.getDiscount();
                    if (discount != null && (doubleOrNull = StringsKt.toDoubleOrNull(discount)) != null) {
                        doubleOrNull.doubleValue();
                    }
                    if (dDoubleValue > d) {
                        doubleRef.element += dDoubleValue;
                    }
                    d2 += dDoubleValue2;
                    i++;
                    d = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                }
                this.feeAmount.setText(String.valueOf(d2));
                this.feeBalance.setText(String.valueOf(doubleRef.element));
                this.this$0.setTotal(doubleRef.element);
                CheckBox checkBox = this.checkBox;
                final FeesMainEngineerAdapter feesMainEngineerAdapter = this.this$0;
                checkBox.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.fees.FeesMainEngineerAdapter$ViewHolder$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        FeesMainEngineerAdapter.ViewHolder.onBind$lambda$0(this.f$0, doubleRef, feesMainEngineerAdapter, position, view);
                    }
                });
                TextView textView = this.detailBtn;
                final FeesMainEngineerAdapter feesMainEngineerAdapter2 = this.this$0;
                textView.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.fees.FeesMainEngineerAdapter$ViewHolder$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        FeesMainEngineerAdapter.ViewHolder.onBind$lambda$1(feesMainEngineerAdapter2, position, view);
                    }
                });
                this.this$0.notifyDataChanged(position);
            } catch (Exception unused) {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onBind$lambda$0(ViewHolder this$0, Ref.DoubleRef balance, FeesMainEngineerAdapter this$1, int i, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(balance, "$balance");
            Intrinsics.checkNotNullParameter(this$1, "this$1");
            if (this$0.checkBox.isChecked() && balance.element > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                this$1.getSelected().set(i, "true");
                this$1.getSelectedTotal().set(i, this$0.feeBalance.getText().toString());
                CallBack callBack = this$1.listener;
                if (callBack != null) {
                    callBack.updateSelected(this$1.getSelected(), this$1.getSelectedTotal());
                    return;
                }
                return;
            }
            this$1.getSelected().set(i, "false");
            this$1.getSelectedTotal().set(i, "0.00");
            CallBack callBack2 = this$1.listener;
            if (callBack2 != null) {
                callBack2.updateSelected(this$1.getSelected(), this$1.getSelectedTotal());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onBind$lambda$1(FeesMainEngineerAdapter this$0, int i, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this$0.getDeatilPosition().set(i, "clicked");
            CallBack callBack = this$0.listener;
            if (callBack != null) {
                callBack.selectedIds(i);
            }
        }
    }

    public final void setCallBack(FeeMainNewFragment context) {
        this.listener = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(BaseViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.onBind(position);
    }

    public final void notifyDataChanged(int position) {
        notifyItemChanged(position);
    }

    public final void addItems(ArrayList<FeeEngineer> _list, Context _context) {
        Intrinsics.checkNotNullParameter(_list, "_list");
        Intrinsics.checkNotNullParameter(_context, "_context");
        this.total = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        this.selectedTotal.clear();
        this.selected.clear();
        this.list.clear();
        this.list.addAll(_list);
        this.context = _context;
        notifyDataSetChanged();
    }
}