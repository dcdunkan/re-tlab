package in.etuwa.app.ui.hostelnew;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.itextpdf.styledxmlparser.css.CommonCssConstants;
import in.etuwa.app.R;
import in.etuwa.app.data.model.hostel.HostelFee;
import in.etuwa.app.data.model.hostelnew.HostelNewAdmission;
import in.etuwa.app.helper.EmptyViewHolder;
import in.etuwa.app.ui.base.BaseViewHolder;
import in.etuwa.app.ui.feenewengineer.payment.feeconfirmdialog.FeeConfirmDialogKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: HostelNewAdmissionCombinedAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class HostelNewAdmissionCombinedAdapter extends RecyclerView.Adapter<BaseViewHolder> {
    private CallBack listener;
    private int total;
    private final ArrayList<HostelFee> flatList = new ArrayList<>();
    private List<String> selected = new ArrayList();
    private List<String> selectedTotal = new ArrayList();
    private final List<Double> originalBalances = new ArrayList();
    private ArrayList<HostelNewAdmission> admissionsList = new ArrayList<>();

    /* JADX INFO: compiled from: HostelNewAdmissionCombinedAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007"}, d2 = {"Lin/etuwa/app/ui/hostelnew/HostelNewAdmissionCombinedAdapter$CallBack;", "", "feeClickedAdmissionPartial", "", "viewAdmissionBtnClickedPartial", CommonCssConstants.POSITION, "", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface CallBack {
        void feeClickedAdmissionPartial();

        void viewAdmissionBtnClickedPartial(int position);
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

    public final int getTotal() {
        return this.total;
    }

    public final void setTotal(int i) {
        this.total = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (!this.flatList.isEmpty()) {
            return this.flatList.size();
        }
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return !this.flatList.isEmpty() ? 1 : 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public BaseViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 1) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.row_hostel_paret, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "from(parent.context)\n   …tel_paret, parent, false)");
            return new ViewHolder(this, viewInflate);
        }
        View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_empty_view, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate2, "from(parent.context)\n   …mpty_view, parent, false)");
        return new EmptyViewHolder(viewInflate2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(BaseViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.onBind(position);
    }

    /* JADX INFO: compiled from: HostelNewAdmissionCombinedAdapter.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0010\u001a\u00020\u0011H\u0014J\u0010\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0014H\u0017R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \u0007*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \u0007*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lin/etuwa/app/ui/hostelnew/HostelNewAdmissionCombinedAdapter$ViewHolder;", "Lin/etuwa/app/ui/base/BaseViewHolder;", "itemView", "Landroid/view/View;", "(Lin/etuwa/app/ui/hostelnew/HostelNewAdmissionCombinedAdapter;Landroid/view/View;)V", "amount", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "balance", "Landroid/widget/EditText;", "checkBox", "Landroid/widget/CheckBox;", "detailBtn", "lateFee", "month", "paid", "clear", "", "onBind", CommonCssConstants.POSITION, "", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class ViewHolder extends BaseViewHolder {
        private final TextView amount;
        private final EditText balance;
        private final CheckBox checkBox;
        private final TextView detailBtn;
        private final TextView lateFee;
        private final TextView month;
        private final TextView paid;
        final /* synthetic */ HostelNewAdmissionCombinedAdapter this$0;

        @Override // in.etuwa.app.ui.base.BaseViewHolder
        protected void clear() {
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(HostelNewAdmissionCombinedAdapter hostelNewAdmissionCombinedAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = hostelNewAdmissionCombinedAdapter;
            this.month = (TextView) itemView.findViewById(R.id.hostel_installment);
            this.amount = (TextView) itemView.findViewById(R.id.hostel_main_amount);
            this.paid = (TextView) itemView.findViewById(R.id.hostel_main_paid);
            this.balance = (EditText) itemView.findViewById(R.id.hostel_main_balance);
            this.lateFee = (TextView) itemView.findViewById(R.id.hostel_late_fee);
            this.detailBtn = (TextView) itemView.findViewById(R.id.hostel_fee_detail);
            this.checkBox = (CheckBox) itemView.findViewById(R.id.installment_check);
        }

        @Override // in.etuwa.app.ui.base.BaseViewHolder
        public void onBind(final int position) {
            super.onBind(position);
            try {
                Object obj = this.this$0.flatList.get(position);
                Intrinsics.checkNotNullExpressionValue(obj, "flatList[position]");
                final HostelFee hostelFee = (HostelFee) obj;
                final double dDoubleValue = ((Number) this.this$0.originalBalances.get(position)).doubleValue();
                this.checkBox.setOnCheckedChangeListener(null);
                Object tag = this.balance.getTag();
                if (tag != null) {
                    this.balance.removeTextChangedListener((TextWatcher) tag);
                }
                this.checkBox.setChecked(Intrinsics.areEqual(this.this$0.getSelected().get(position), "true"));
                this.month.setText(hostelFee.getName());
                this.amount.setText(String.valueOf(hostelFee.getAmount()));
                this.paid.setText(String.valueOf(hostelFee.getPaid()));
                this.lateFee.setText(String.valueOf(hostelFee.getFine()));
                this.balance.setText(String.valueOf(hostelFee.getBalance()));
                boolean zIsChecked = this.checkBox.isChecked();
                this.balance.setEnabled(zIsChecked);
                this.balance.setFocusable(zIsChecked);
                this.balance.setFocusableInTouchMode(zIsChecked);
                this.balance.setClickable(zIsChecked);
                this.balance.setCursorVisible(zIsChecked);
                if (dDoubleValue <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    this.checkBox.setVisibility(8);
                    this.detailBtn.setVisibility(8);
                    this.checkBox.setChecked(false);
                    this.balance.setEnabled(false);
                    this.balance.setFocusable(false);
                    this.balance.setFocusableInTouchMode(false);
                } else {
                    this.checkBox.setVisibility(0);
                    this.detailBtn.setVisibility(0);
                }
                CheckBox checkBox = this.checkBox;
                final HostelNewAdmissionCombinedAdapter hostelNewAdmissionCombinedAdapter = this.this$0;
                checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: in.etuwa.app.ui.hostelnew.HostelNewAdmissionCombinedAdapter$ViewHolder$$ExternalSyntheticLambda0
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                        HostelNewAdmissionCombinedAdapter.ViewHolder.onBind$lambda$2(this.f$0, hostelFee, hostelNewAdmissionCombinedAdapter, position, dDoubleValue, compoundButton, z);
                    }
                });
                final HostelNewAdmissionCombinedAdapter hostelNewAdmissionCombinedAdapter2 = this.this$0;
                TextWatcher textWatcher = new TextWatcher() { // from class: in.etuwa.app.ui.hostelnew.HostelNewAdmissionCombinedAdapter$ViewHolder$onBind$watcher$1
                    @Override // android.text.TextWatcher
                    public void afterTextChanged(Editable s) {
                    }

                    @Override // android.text.TextWatcher
                    public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                    }

                    @Override // android.text.TextWatcher
                    public void onTextChanged(CharSequence s, int start, int before, int count) {
                        Integer intOrNull;
                        if (this.this$0.checkBox.isChecked() && (intOrNull = StringsKt.toIntOrNull(String.valueOf(s))) != null) {
                            int iIntValue = intOrNull.intValue();
                            if (iIntValue <= 0) {
                                this.this$0.balance.setError("Amount should be greater than 0");
                                return;
                            }
                            double d = iIntValue;
                            if (d > dDoubleValue) {
                                HostelNewAdmissionCombinedAdapter$ViewHolder$onBind$watcher$1 hostelNewAdmissionCombinedAdapter$ViewHolder$onBind$watcher$1 = this;
                                this.this$0.balance.removeTextChangedListener(hostelNewAdmissionCombinedAdapter$ViewHolder$onBind$watcher$1);
                                this.this$0.balance.setText(String.valueOf((int) dDoubleValue));
                                this.this$0.balance.setSelection(this.this$0.balance.getText().length());
                                this.this$0.balance.addTextChangedListener(hostelNewAdmissionCombinedAdapter$ViewHolder$onBind$watcher$1);
                                hostelFee.setBalance((int) dDoubleValue);
                                hostelNewAdmissionCombinedAdapter2.getSelectedTotal().set(position, String.valueOf((int) dDoubleValue));
                                this.this$0.balance.setError("Cannot exceed ₹" + dDoubleValue);
                                HostelNewAdmissionCombinedAdapter.CallBack callBack = hostelNewAdmissionCombinedAdapter2.listener;
                                if (callBack != null) {
                                    callBack.feeClickedAdmissionPartial();
                                    return;
                                }
                                return;
                            }
                            this.this$0.balance.setError(null);
                            hostelFee.setBalance(d);
                            hostelNewAdmissionCombinedAdapter2.getSelectedTotal().set(position, String.valueOf(iIntValue));
                            HostelNewAdmissionCombinedAdapter.CallBack callBack2 = hostelNewAdmissionCombinedAdapter2.listener;
                            if (callBack2 != null) {
                                callBack2.feeClickedAdmissionPartial();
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
        public static final void onBind$lambda$2(ViewHolder this$0, HostelFee hostel, HostelNewAdmissionCombinedAdapter this$1, int i, double d, CompoundButton compoundButton, boolean z) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(hostel, "$hostel");
            Intrinsics.checkNotNullParameter(this$1, "this$1");
            Intrinsics.checkNotNullParameter(compoundButton, "<anonymous parameter 0>");
            this$0.balance.setEnabled(z);
            this$0.balance.setFocusable(z);
            this$0.balance.setFocusableInTouchMode(z);
            this$0.balance.setClickable(z);
            this$0.balance.setCursorVisible(z);
            hostel.set_selected(Boolean.valueOf(z));
            if (z) {
                this$1.getSelected().set(i, "true");
                this$1.getSelectedTotal().set(i, String.valueOf(hostel.getBalance()));
            } else {
                EditText editText = this$0.balance;
                Object tag = editText.getTag();
                editText.removeTextChangedListener(tag instanceof TextWatcher ? (TextWatcher) tag : null);
                int i2 = (int) d;
                this$0.balance.setText(String.valueOf(i2));
                hostel.setBalance(i2);
                Object tag2 = this$0.balance.getTag();
                if (tag2 != null) {
                    this$0.balance.addTextChangedListener((TextWatcher) tag2);
                }
                this$1.getSelected().set(i, "false");
                this$1.getSelectedTotal().set(i, "0");
            }
            CallBack callBack = this$1.listener;
            if (callBack != null) {
                callBack.feeClickedAdmissionPartial();
            }
        }
    }

    public final void setCallBack(HostelNewFragment context) {
        this.listener = context;
    }

    public final ArrayList<HostelNewAdmission> getItems() {
        return this.admissionsList;
    }

    public final void submitAdmissions(ArrayList<HostelNewAdmission> admissions) {
        Intrinsics.checkNotNullParameter(admissions, "admissions");
        this.admissionsList.clear();
        this.flatList.clear();
        this.selected.clear();
        this.selectedTotal.clear();
        this.originalBalances.clear();
        this.admissionsList = admissions;
        Iterator<HostelNewAdmission> it = admissions.iterator();
        while (it.hasNext()) {
            this.flatList.addAll(it.next().getPayment());
        }
        int size = this.flatList.size();
        for (int i = 0; i < size; i++) {
            this.selected.add("false");
            this.selectedTotal.add("0");
        }
        Iterator<T> it2 = this.flatList.iterator();
        while (it2.hasNext()) {
            this.originalBalances.add(Double.valueOf(((HostelFee) it2.next()).getBalance()));
        }
        notifyDataSetChanged();
    }

    public final void unCheckFees() {
        int size = this.flatList.size();
        for (int i = 0; i < size; i++) {
            this.flatList.get(i).set_selected(false);
            this.selected.set(i, "false");
            this.selectedTotal.set(i, "0");
        }
        notifyDataSetChanged();
    }
}