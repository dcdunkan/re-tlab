package in.etuwa.app.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import in.etuwa.app.R;

/* JADX INFO: loaded from: classes3.dex */
public final class RowHostelFeeCombinedBinding implements ViewBinding {
    private final LinearLayout rootView;
    public final TextView tvFeeAmount;
    public final TextView tvFeeBalance;
    public final TextView tvFeeFine;
    public final TextView tvFeeName;
    public final TextView tvFeePaid;
    public final TextView tvInstallmentLabel;
    public final TextView tvMonthYear;

    private RowHostelFeeCombinedBinding(LinearLayout rootView, TextView tvFeeAmount, TextView tvFeeBalance, TextView tvFeeFine, TextView tvFeeName, TextView tvFeePaid, TextView tvInstallmentLabel, TextView tvMonthYear) {
        this.rootView = rootView;
        this.tvFeeAmount = tvFeeAmount;
        this.tvFeeBalance = tvFeeBalance;
        this.tvFeeFine = tvFeeFine;
        this.tvFeeName = tvFeeName;
        this.tvFeePaid = tvFeePaid;
        this.tvInstallmentLabel = tvInstallmentLabel;
        this.tvMonthYear = tvMonthYear;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static RowHostelFeeCombinedBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static RowHostelFeeCombinedBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.row_hostel_fee_combined, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static RowHostelFeeCombinedBinding bind(View rootView) {
        int i = R.id.tv_fee_amount;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.tv_fee_balance;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView2 != null) {
                i = R.id.tv_fee_fine;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView3 != null) {
                    i = R.id.tv_fee_name;
                    TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView4 != null) {
                        i = R.id.tv_fee_paid;
                        TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView5 != null) {
                            i = R.id.tv_installment_label;
                            TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView6 != null) {
                                i = R.id.tv_month_year;
                                TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView7 != null) {
                                    return new RowHostelFeeCombinedBinding((LinearLayout) rootView, textView, textView2, textView3, textView4, textView5, textView6, textView7);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}