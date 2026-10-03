package in.etuwa.app.ui.fees;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.checkbox.MaterialCheckBox;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.itextpdf.styledxmlparser.css.CommonCssConstants;
import in.etuwa.app.R;
import in.etuwa.app.data.model.feeengineer.payment.FeeEngineerInstallment;
import in.etuwa.app.helper.EmptyViewHolder;
import in.etuwa.app.ui.base.BaseViewHolder;
import in.etuwa.app.ui.feenewengineer.payment.feeconfirmdialog.FeeConfirmDialogKt;
import in.etuwa.app.ui.hostel.tkmhostel.fee.payconfirm.HostelFeeConfirmFragmentKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: FeePartialPaymentAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class FeePartialPaymentAdapter extends RecyclerView.Adapter<BaseViewHolder> {
    private CallBack listener;
    private final ArrayList<FeeEngineerInstallment> fee = new ArrayList<>();
    private int count = -1;
    private String baseUrl = "";
    private List<String> selected = new ArrayList();
    private List<String> selectedTotal = new ArrayList();
    private final List<Double> originalBalances = new ArrayList();

    /* JADX INFO: compiled from: FeePartialPaymentAdapter.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005H&J$\u0010\u0007\u001a\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\tH&¨\u0006\u000b"}, d2 = {"Lin/etuwa/app/ui/fees/FeePartialPaymentAdapter$CallBack;", "", "selectedIds", "", HostelFeeConfirmFragmentKt.ARG_MONTHS, "Ljava/util/HashMap;", "", "updateSelected2", "sel", "", FeeConfirmDialogKt.ARG_TOTAL, "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface CallBack {
        void selectedIds(HashMap<String, String> months);

        void updateSelected2(List<String> sel, List<String> total);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return 1;
    }

    public final int getCount() {
        return this.count;
    }

    public final void setCount(int i) {
        this.count = i;
    }

    public final String getBaseUrl() {
        return this.baseUrl;
    }

    public final void setBaseUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.baseUrl = str;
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

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public BaseViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 0) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_empty_view, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "from(parent.context).inf…mpty_view, parent, false)");
            return new EmptyViewHolder(viewInflate);
        }
        if (viewType == 1) {
            View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.row_fee_partial_new, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate2, "from(parent.context)\n   …rtial_new, parent, false)");
            return new ViewHolder(this, viewInflate2);
        }
        View viewInflate3 = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_empty_view, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate3, "from(parent.context).inf…  false\n                )");
        return new EmptyViewHolder(viewInflate3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.fee.size() > 0) {
            return this.fee.size();
        }
        return 1;
    }

    /* JADX INFO: compiled from: FeePartialPaymentAdapter.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0012\u001a\u00020\u0013H\u0014J\u0010\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0016H\u0017R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \u0007*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \u0007*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n \u0007*\u0004\u0018\u00010\u000e0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lin/etuwa/app/ui/fees/FeePartialPaymentAdapter$ViewHolder;", "Lin/etuwa/app/ui/base/BaseViewHolder;", "itemView", "Landroid/view/View;", "(Lin/etuwa/app/ui/fees/FeePartialPaymentAdapter;Landroid/view/View;)V", "amount", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "balance", "Landroid/widget/EditText;", "checkBox", "Lcom/google/android/material/checkbox/MaterialCheckBox;", FirebaseAnalytics.Param.DISCOUNT, "discountLyt", "Landroid/widget/LinearLayout;", "name", "paid", "scholarship", "clear", "", "onBind", CommonCssConstants.POSITION, "", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class ViewHolder extends BaseViewHolder {
        private final TextView amount;
        private final EditText balance;
        private final MaterialCheckBox checkBox;
        private final TextView discount;
        private final LinearLayout discountLyt;
        private final TextView name;
        private final TextView paid;
        private final TextView scholarship;
        final /* synthetic */ FeePartialPaymentAdapter this$0;

        @Override // in.etuwa.app.ui.base.BaseViewHolder
        protected void clear() {
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(FeePartialPaymentAdapter feePartialPaymentAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = feePartialPaymentAdapter;
            this.name = (TextView) itemView.findViewById(R.id.engnr_fee_name);
            this.amount = (TextView) itemView.findViewById(R.id.engnr_amount_lbl);
            this.scholarship = (TextView) itemView.findViewById(R.id.engnr_scholorship_lbl);
            this.paid = (TextView) itemView.findViewById(R.id.engnr_paid_lbl);
            this.balance = (EditText) itemView.findViewById(R.id.engnr_balance_lbl);
            this.discount = (TextView) itemView.findViewById(R.id.engnr_discount_lbl);
            this.discountLyt = (LinearLayout) itemView.findViewById(R.id.discount_lyt);
            this.checkBox = (MaterialCheckBox) itemView.findViewById(R.id.fee_engnr_check_box);
        }

        @Override // in.etuwa.app.ui.base.BaseViewHolder
        public void onBind(final int position) {
            super.onBind(position);
            try {
                Object obj = this.this$0.fee.get(position);
                Intrinsics.checkNotNullExpressionValue(obj, "fee[position]");
                final FeeEngineerInstallment feeEngineerInstallment = (FeeEngineerInstallment) obj;
                final double dDoubleValue = ((Number) this.this$0.originalBalances.get(position)).doubleValue();
                this.checkBox.setOnCheckedChangeListener(null);
                Object tag = this.balance.getTag();
                if (tag != null) {
                    this.balance.removeTextChangedListener((TextWatcher) tag);
                }
                this.checkBox.setChecked(Intrinsics.areEqual(this.this$0.getSelected().get(position), "true"));
                if (dDoubleValue <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    this.checkBox.setVisibility(8);
                    this.checkBox.setChecked(false);
                    this.balance.setEnabled(false);
                    this.balance.setFocusable(false);
                    this.balance.setFocusableInTouchMode(false);
                    this.this$0.getSelected().set(position, "false");
                    this.this$0.getSelectedTotal().set(position, "0.00");
                } else {
                    this.checkBox.setVisibility(0);
                    this.balance.setEnabled(this.checkBox.isChecked());
                    this.balance.setFocusable(this.checkBox.isChecked());
                    this.balance.setFocusableInTouchMode(this.checkBox.isChecked());
                }
                if (StringsKt.contains$default((CharSequence) this.this$0.getBaseUrl(), (CharSequence) "sjcetpalai", false, 2, (Object) null)) {
                    this.discountLyt.setVisibility(8);
                }
                this.name.setText(feeEngineerInstallment.getFeehead());
                this.amount.setText(feeEngineerInstallment.getFees());
                this.scholarship.setText(feeEngineerInstallment.getScholarship());
                this.balance.setText(feeEngineerInstallment.getBalance());
                this.discount.setText(feeEngineerInstallment.getDiscount());
                MaterialCheckBox materialCheckBox = this.checkBox;
                final FeePartialPaymentAdapter feePartialPaymentAdapter = this.this$0;
                materialCheckBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: in.etuwa.app.ui.fees.FeePartialPaymentAdapter$ViewHolder$$ExternalSyntheticLambda0
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                        FeePartialPaymentAdapter.ViewHolder.onBind$lambda$2(this.f$0, feePartialPaymentAdapter, position, feeEngineerInstallment, dDoubleValue, compoundButton, z);
                    }
                });
                final FeePartialPaymentAdapter feePartialPaymentAdapter2 = this.this$0;
                TextWatcher textWatcher = new TextWatcher() { // from class: in.etuwa.app.ui.fees.FeePartialPaymentAdapter$ViewHolder$onBind$watcher$1
                    @Override // android.text.TextWatcher
                    public void afterTextChanged(Editable s) {
                    }

                    @Override // android.text.TextWatcher
                    public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                    }

                    @Override // android.text.TextWatcher
                    public void onTextChanged(CharSequence s, int start, int before, int count) {
                        if (this.this$0.checkBox.isChecked()) {
                            Double doubleOrNull = StringsKt.toDoubleOrNull(String.valueOf(s));
                            if (doubleOrNull == null) {
                                this.this$0.balance.setError("Invalid amount");
                                return;
                            }
                            if (doubleOrNull.doubleValue() <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                                this.this$0.balance.setError("Amount should be greater than 0");
                                return;
                            }
                            if (doubleOrNull.doubleValue() > dDoubleValue) {
                                FeePartialPaymentAdapter$ViewHolder$onBind$watcher$1 feePartialPaymentAdapter$ViewHolder$onBind$watcher$1 = this;
                                this.this$0.balance.removeTextChangedListener(feePartialPaymentAdapter$ViewHolder$onBind$watcher$1);
                                this.this$0.balance.setText(String.valueOf(dDoubleValue));
                                this.this$0.balance.setSelection(this.this$0.balance.getText().length());
                                this.this$0.balance.addTextChangedListener(feePartialPaymentAdapter$ViewHolder$onBind$watcher$1);
                                feeEngineerInstallment.setBalance(String.valueOf(dDoubleValue));
                                feePartialPaymentAdapter2.getSelectedTotal().set(position, String.valueOf(dDoubleValue));
                                this.this$0.balance.setError("Cannot exceed ₹" + dDoubleValue);
                                FeePartialPaymentAdapter.CallBack callBack = feePartialPaymentAdapter2.listener;
                                if (callBack != null) {
                                    callBack.updateSelected2(feePartialPaymentAdapter2.getSelected(), feePartialPaymentAdapter2.getSelectedTotal());
                                    return;
                                }
                                return;
                            }
                            this.this$0.balance.setError(null);
                            feeEngineerInstallment.setBalance(doubleOrNull.toString());
                            feePartialPaymentAdapter2.getSelectedTotal().set(position, doubleOrNull.toString());
                            FeePartialPaymentAdapter.CallBack callBack2 = feePartialPaymentAdapter2.listener;
                            if (callBack2 != null) {
                                callBack2.updateSelected2(feePartialPaymentAdapter2.getSelected(), feePartialPaymentAdapter2.getSelectedTotal());
                            }
                        }
                    }
                };
                this.balance.addTextChangedListener(textWatcher);
                this.balance.setTag(textWatcher);
            } catch (Exception unused) {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onBind$lambda$2(ViewHolder this$0, FeePartialPaymentAdapter this$1, int i, FeeEngineerInstallment fee, double d, CompoundButton compoundButton, boolean z) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(this$1, "this$1");
            Intrinsics.checkNotNullParameter(fee, "$fee");
            Intrinsics.checkNotNullParameter(compoundButton, "<anonymous parameter 0>");
            this$0.balance.setEnabled(z);
            this$0.balance.setFocusable(z);
            this$0.balance.setFocusableInTouchMode(z);
            if (z) {
                this$1.getSelected().set(i, "true");
                List<String> selectedTotal = this$1.getSelectedTotal();
                String balance = fee.getBalance();
                selectedTotal.set(i, balance != null ? balance : "0.00");
            } else {
                EditText editText = this$0.balance;
                Object tag = editText.getTag();
                editText.removeTextChangedListener(tag instanceof TextWatcher ? (TextWatcher) tag : null);
                this$0.balance.setText(String.valueOf(d));
                fee.setBalance(String.valueOf(d));
                Object tag2 = this$0.balance.getTag();
                if (tag2 != null) {
                    this$0.balance.addTextChangedListener((TextWatcher) tag2);
                }
                this$1.getSelected().set(i, "false");
                this$1.getSelectedTotal().set(i, "0.00");
            }
            CallBack callBack = this$1.listener;
            if (callBack != null) {
                callBack.updateSelected2(this$1.getSelected(), this$1.getSelectedTotal());
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(BaseViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.onBind(position);
    }

    public final void notifyDataChanged(int position) {
        notifyItemChanged(position);
    }

    public final void addItems(ArrayList<FeeEngineerInstallment> list, Integer pos, String baseUrl) {
        Double doubleOrNull;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        this.fee.clear();
        this.fee.addAll(list);
        this.originalBalances.clear();
        this.selected.clear();
        this.selectedTotal.clear();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            this.selected.add("false");
            this.selectedTotal.add("0.00");
        }
        for (FeeEngineerInstallment feeEngineerInstallment : list) {
            List<Double> list2 = this.originalBalances;
            String balance = feeEngineerInstallment.getBalance();
            list2.add(Double.valueOf((balance == null || (doubleOrNull = StringsKt.toDoubleOrNull(balance)) == null) ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : doubleOrNull.doubleValue()));
        }
        this.baseUrl = baseUrl;
        notifyDataSetChanged();
    }

    public final void setCallBack(FeeMainNewFragment context) {
        this.listener = context;
    }
}