package in.etuwa.app.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.checkbox.MaterialCheckBox;
import in.etuwa.app.R;

/* JADX INFO: loaded from: classes3.dex */
public final class RowFeePartialNewBinding implements ViewBinding {
    public final LinearLayout amountSection;
    public final MaterialCardView cardHost;
    public final TextView engnrAmountLbl;
    public final EditText engnrBalanceLbl;
    public final TextView engnrDiscountLbl;
    public final TextView engnrFeeName;
    public final TextView engnrScholorshipLbl;
    public final MaterialCheckBox feeEngnrCheckBox;
    private final MaterialCardView rootView;

    private RowFeePartialNewBinding(MaterialCardView rootView, LinearLayout amountSection, MaterialCardView cardHost, TextView engnrAmountLbl, EditText engnrBalanceLbl, TextView engnrDiscountLbl, TextView engnrFeeName, TextView engnrScholorshipLbl, MaterialCheckBox feeEngnrCheckBox) {
        this.rootView = rootView;
        this.amountSection = amountSection;
        this.cardHost = cardHost;
        this.engnrAmountLbl = engnrAmountLbl;
        this.engnrBalanceLbl = engnrBalanceLbl;
        this.engnrDiscountLbl = engnrDiscountLbl;
        this.engnrFeeName = engnrFeeName;
        this.engnrScholorshipLbl = engnrScholorshipLbl;
        this.feeEngnrCheckBox = feeEngnrCheckBox;
    }

    @Override // androidx.viewbinding.ViewBinding
    public MaterialCardView getRoot() {
        return this.rootView;
    }

    public static RowFeePartialNewBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static RowFeePartialNewBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.row_fee_partial_new, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static RowFeePartialNewBinding bind(View rootView) {
        int i = R.id.amountSection;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
        if (linearLayout != null) {
            MaterialCardView materialCardView = (MaterialCardView) rootView;
            i = R.id.engnr_amount_lbl;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.engnr_balance_lbl;
                EditText editText = (EditText) ViewBindings.findChildViewById(rootView, i);
                if (editText != null) {
                    i = R.id.engnr_discount_lbl;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView2 != null) {
                        i = R.id.engnr_fee_name;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView3 != null) {
                            i = R.id.engnr_scholorship_lbl;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView4 != null) {
                                i = R.id.fee_engnr_check_box;
                                MaterialCheckBox materialCheckBox = (MaterialCheckBox) ViewBindings.findChildViewById(rootView, i);
                                if (materialCheckBox != null) {
                                    return new RowFeePartialNewBinding(materialCardView, linearLayout, materialCardView, textView, editText, textView2, textView3, textView4, materialCheckBox);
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