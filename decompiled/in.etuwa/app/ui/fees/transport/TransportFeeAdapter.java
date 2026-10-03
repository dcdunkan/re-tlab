package in.etuwa.app.ui.fees.transport;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.itextpdf.styledxmlparser.css.CommonCssConstants;
import in.etuwa.app.R;
import in.etuwa.app.data.model.transport.TransportInstallments;
import in.etuwa.app.helper.EmptyViewHolder;
import in.etuwa.app.ui.base.BaseViewHolder;
import in.etuwa.app.ui.feenewengineer.payment.feeconfirmdialog.FeeConfirmDialogKt;
import in.etuwa.app.ui.transportmain.TransportMainFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TransportFeeAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class TransportFeeAdapter extends RecyclerView.Adapter<BaseViewHolder> {
    private boolean isBalEditable;
    private CallBack listener;
    private final ArrayList<TransportInstallments> list = new ArrayList<>();
    private List<String> selected = new ArrayList();
    private List<String> selectedTotal = new ArrayList();
    private final List<Double> originalBalances = new ArrayList();

    /* JADX INFO: compiled from: TransportFeeAdapter.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&¨\u0006\b"}, d2 = {"Lin/etuwa/app/ui/fees/transport/TransportFeeAdapter$CallBack;", "", "updateSelected", "", "sel", "", "", FeeConfirmDialogKt.ARG_TOTAL, "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface CallBack {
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

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public BaseViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 0) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_empty_view, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "from(parent.context).inf…mpty_view, parent, false)");
            return new EmptyViewHolder(viewInflate);
        }
        if (viewType == 1) {
            View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.row_transport, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate2, "from(parent.context)\n   …transport, parent, false)");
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

    /* JADX INFO: compiled from: TransportFeeAdapter.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0011\u001a\u00020\u0012H\u0014J\u0010\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0015H\u0016R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \u0007*\u0004\u0018\u00010\n0\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \u0007*\u0004\u0018\u00010\f0\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lin/etuwa/app/ui/fees/transport/TransportFeeAdapter$ViewHolder;", "Lin/etuwa/app/ui/base/BaseViewHolder;", "itemView", "Landroid/view/View;", "(Lin/etuwa/app/ui/fees/transport/TransportFeeAdapter;Landroid/view/View;)V", "adjustment", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "amount", "balance", "Landroid/widget/EditText;", "checkBox", "Landroid/widget/CheckBox;", "paid", "particular", "particularPaid", NotificationCompat.CATEGORY_STATUS, "clear", "", "onBind", CommonCssConstants.POSITION, "", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class ViewHolder extends BaseViewHolder {
        private TextView adjustment;
        private TextView amount;
        private EditText balance;
        private CheckBox checkBox;
        private TextView paid;
        private TextView particular;
        private TextView particularPaid;
        private TextView status;
        final /* synthetic */ TransportFeeAdapter this$0;

        @Override // in.etuwa.app.ui.base.BaseViewHolder
        protected void clear() {
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(TransportFeeAdapter transportFeeAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = transportFeeAdapter;
            this.particular = (TextView) itemView.findViewById(R.id.transport_particular_tv);
            this.particularPaid = (TextView) itemView.findViewById(R.id.transport_particular_tv_paid);
            this.checkBox = (CheckBox) itemView.findViewById(R.id.fee_transport_check_box);
            this.balance = (EditText) itemView.findViewById(R.id.transport_balance_tv);
            this.amount = (TextView) itemView.findViewById(R.id.transport_amount_tv);
            this.adjustment = (TextView) itemView.findViewById(R.id.transport_adjustment_tv);
            this.paid = (TextView) itemView.findViewById(R.id.transport_paid_tv);
            this.status = (TextView) itemView.findViewById(R.id.transport_status_tv);
        }

        @Override // in.etuwa.app.ui.base.BaseViewHolder
        public void onBind(final int position) {
            super.onBind(position);
            try {
                Object obj = this.this$0.list.get(position);
                Intrinsics.checkNotNullExpressionValue(obj, "list[position]");
                final TransportInstallments transportInstallments = (TransportInstallments) obj;
                final double dDoubleValue = ((Number) this.this$0.originalBalances.get(position)).doubleValue();
                this.checkBox.setOnCheckedChangeListener(null);
                Object tag = this.balance.getTag();
                if (tag != null) {
                    this.balance.removeTextChangedListener((TextWatcher) tag);
                }
                this.checkBox.setChecked(Intrinsics.areEqual(this.this$0.getSelected().get(position), "true"));
                this.particular.setText(transportInstallments.getParticular());
                this.particularPaid.setText(transportInstallments.getParticular());
                this.balance.setText(String.valueOf(transportInstallments.getBalance()));
                boolean z = this.checkBox.isChecked() && this.this$0.isBalEditable;
                this.balance.setEnabled(z);
                this.balance.setFocusable(z);
                this.balance.setFocusableInTouchMode(z);
                this.balance.setClickable(z);
                this.balance.setCursorVisible(z);
                this.amount.setText(transportInstallments.getAmount());
                this.adjustment.setText(transportInstallments.getAdjustment());
                this.paid.setText(transportInstallments.getPaid());
                if (dDoubleValue <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    this.checkBox.setVisibility(8);
                    this.particular.setVisibility(8);
                    this.particularPaid.setVisibility(0);
                    this.checkBox.setChecked(false);
                    this.balance.setEnabled(false);
                    this.balance.setFocusable(false);
                    this.balance.setFocusableInTouchMode(false);
                } else {
                    this.checkBox.setVisibility(0);
                    this.particular.setVisibility(0);
                    this.particularPaid.setVisibility(8);
                }
                if (transportInstallments.getFullpaid()) {
                    this.status.setText("Paid");
                } else {
                    this.status.setText("Not Paid");
                }
                CheckBox checkBox = this.checkBox;
                final TransportFeeAdapter transportFeeAdapter = this.this$0;
                checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: in.etuwa.app.ui.fees.transport.TransportFeeAdapter$ViewHolder$$ExternalSyntheticLambda0
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                        TransportFeeAdapter.ViewHolder.onBind$lambda$2(transportFeeAdapter, this, position, transportInstallments, dDoubleValue, compoundButton, z2);
                    }
                });
                final TransportFeeAdapter transportFeeAdapter2 = this.this$0;
                TextWatcher textWatcher = new TextWatcher() { // from class: in.etuwa.app.ui.fees.transport.TransportFeeAdapter$ViewHolder$onBind$watcher$1
                    @Override // android.text.TextWatcher
                    public void afterTextChanged(Editable s) {
                    }

                    @Override // android.text.TextWatcher
                    public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                    }

                    @Override // android.text.TextWatcher
                    public void onTextChanged(CharSequence s, int start, int before, int count) {
                        Integer intOrNull;
                        if (this.this$0.checkBox.isChecked() && transportFeeAdapter2.isBalEditable && (intOrNull = StringsKt.toIntOrNull(String.valueOf(s))) != null) {
                            int iIntValue = intOrNull.intValue();
                            if (iIntValue <= 0) {
                                this.this$0.balance.setError("Amount should be greater than 0");
                                return;
                            }
                            if (iIntValue > dDoubleValue) {
                                TransportFeeAdapter$ViewHolder$onBind$watcher$1 transportFeeAdapter$ViewHolder$onBind$watcher$1 = this;
                                this.this$0.balance.removeTextChangedListener(transportFeeAdapter$ViewHolder$onBind$watcher$1);
                                this.this$0.balance.setText(String.valueOf((int) dDoubleValue));
                                this.this$0.balance.setSelection(this.this$0.balance.getText().length());
                                this.this$0.balance.addTextChangedListener(transportFeeAdapter$ViewHolder$onBind$watcher$1);
                                transportInstallments.setBalance((int) dDoubleValue);
                                transportFeeAdapter2.getSelectedTotal().set(position, String.valueOf((int) dDoubleValue));
                                this.this$0.balance.setError("Cannot exceed ₹" + dDoubleValue);
                                TransportFeeAdapter.CallBack callBack = transportFeeAdapter2.listener;
                                if (callBack != null) {
                                    callBack.updateSelected(transportFeeAdapter2.getSelected(), transportFeeAdapter2.getSelectedTotal());
                                    return;
                                }
                                return;
                            }
                            this.this$0.balance.setError(null);
                            transportInstallments.setBalance(iIntValue);
                            transportFeeAdapter2.getSelectedTotal().set(position, String.valueOf(iIntValue));
                            TransportFeeAdapter.CallBack callBack2 = transportFeeAdapter2.listener;
                            if (callBack2 != null) {
                                callBack2.updateSelected(transportFeeAdapter2.getSelected(), transportFeeAdapter2.getSelectedTotal());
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
        public static final void onBind$lambda$2(TransportFeeAdapter this$0, ViewHolder this$1, int i, TransportInstallments fee, double d, CompoundButton compoundButton, boolean z) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(this$1, "this$1");
            Intrinsics.checkNotNullParameter(fee, "$fee");
            Intrinsics.checkNotNullParameter(compoundButton, "<anonymous parameter 0>");
            boolean z2 = z && this$0.isBalEditable;
            this$1.balance.setEnabled(z2);
            this$1.balance.setFocusable(z2);
            this$1.balance.setFocusableInTouchMode(z2);
            this$1.balance.setClickable(z2);
            this$1.balance.setCursorVisible(z2);
            if (z) {
                this$0.getSelected().set(i, "true");
                this$0.getSelectedTotal().set(i, String.valueOf(fee.getBalance()));
            } else {
                EditText editText = this$1.balance;
                Object tag = editText.getTag();
                editText.removeTextChangedListener(tag instanceof TextWatcher ? (TextWatcher) tag : null);
                int i2 = (int) d;
                this$1.balance.setText(String.valueOf(i2));
                fee.setBalance(i2);
                Object tag2 = this$1.balance.getTag();
                if (tag2 != null) {
                    this$1.balance.addTextChangedListener((TextWatcher) tag2);
                }
                this$0.getSelected().set(i, "false");
                this$0.getSelectedTotal().set(i, "0");
            }
            CallBack callBack = this$0.listener;
            if (callBack != null) {
                callBack.updateSelected(this$0.getSelected(), this$0.getSelectedTotal());
            }
        }
    }

    public final void setCallBack(TransportFeeFragment context) {
        this.listener = context;
    }

    public final void setCallBackNew(TransportMainFragment context) {
        this.listener = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(BaseViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.onBind(position);
    }

    public final void addItems(ArrayList<TransportInstallments> _list, boolean isBalanceEditable) {
        Intrinsics.checkNotNullParameter(_list, "_list");
        this.selected.clear();
        this.selectedTotal.clear();
        this.originalBalances.clear();
        this.isBalEditable = isBalanceEditable;
        this.list.clear();
        this.list.addAll(_list);
        int size = _list.size();
        for (int i = 0; i < size; i++) {
            this.selected.add("false");
            this.selectedTotal.add("0");
        }
        Iterator<T> it = _list.iterator();
        while (it.hasNext()) {
            this.originalBalances.add(Double.valueOf(((TransportInstallments) it.next()).getBalance()));
        }
        notifyDataSetChanged();
    }

    public final void clearData() {
        this.list.clear();
        notifyDataSetChanged();
    }
}