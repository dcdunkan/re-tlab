package in.etuwa.app.ui.examregistration.examsubjects.disclaimer;

import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.itextpdf.svg.SvgConstants;
import in.etuwa.app.R;
import in.etuwa.app.data.model.examregister.ExamPay;
import in.etuwa.app.databinding.DialogExamDisclaimerBinding;
import in.etuwa.app.ui.base.BaseDialog;
import in.etuwa.app.ui.feenewengineer.payment.feeconfirmdialog.FeeConfirmDialogKt;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ExamDisclaimerDialog.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ExamDisclaimerDialog extends BaseDialog {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private DialogExamDisclaimerBinding _binding;
    private String amount;
    private String disclaimerText;
    private String fine;
    private String fixedAmount;
    private ArrayList<ExamPay> fixedHeads;
    private ExamDisclaimerListener listener;
    private String total;
    private String url = "";

    /* JADX INFO: compiled from: ExamDisclaimerDialog.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001JL\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u001a\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bj\n\u0012\u0004\u0012\u00020\f\u0018\u0001`\rH&¨\u0006\u000e"}, d2 = {"Lin/etuwa/app/ui/examregistration/examsubjects/disclaimer/ExamDisclaimerDialog$ExamDisclaimerListener;", "", "onDisclaimerAgreed", "", "amount", "", "fixedAmount", "fine", FeeConfirmDialogKt.ARG_TOTAL, "url", "fixedHeads", "Ljava/util/ArrayList;", "Lin/etuwa/app/data/model/examregister/ExamPay;", "Lkotlin/collections/ArrayList;", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface ExamDisclaimerListener {
        void onDisclaimerAgreed(String amount, String fixedAmount, String fine, String total, String url, ArrayList<ExamPay> fixedHeads);
    }

    @JvmStatic
    public static final ExamDisclaimerDialog newInstance(String str, String str2, String str3, String str4, String str5, String str6, ArrayList<ExamPay> arrayList) {
        return INSTANCE.newInstance(str, str2, str3, str4, str5, str6, arrayList);
    }

    @Override // in.etuwa.app.ui.base.BaseDialog
    protected void hideProgress() {
    }

    @Override // in.etuwa.app.ui.base.BaseDialog
    protected void showProgress() {
    }

    /* JADX INFO: renamed from: getBinding, reason: from getter */
    private final DialogExamDisclaimerBinding get_binding() {
        return this._binding;
    }

    /* JADX INFO: compiled from: ExamDisclaimerDialog.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JZ\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u001c\b\u0002\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rj\n\u0012\u0004\u0012\u00020\u000e\u0018\u0001`\u000fH\u0007¨\u0006\u0010"}, d2 = {"Lin/etuwa/app/ui/examregistration/examsubjects/disclaimer/ExamDisclaimerDialog$Companion;", "", "()V", "newInstance", "Lin/etuwa/app/ui/examregistration/examsubjects/disclaimer/ExamDisclaimerDialog;", "amount", "", "fixedAmount", "fine", FeeConfirmDialogKt.ARG_TOTAL, "url", "disclaimerText", "fixedHeads", "Ljava/util/ArrayList;", "Lin/etuwa/app/data/model/examregister/ExamPay;", "Lkotlin/collections/ArrayList;", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final ExamDisclaimerDialog newInstance(String amount, String fixedAmount, String fine, String total, String url, String disclaimerText, ArrayList<ExamPay> fixedHeads) {
            Intrinsics.checkNotNullParameter(amount, "amount");
            Intrinsics.checkNotNullParameter(fixedAmount, "fixedAmount");
            Intrinsics.checkNotNullParameter(fine, "fine");
            Intrinsics.checkNotNullParameter(total, "total");
            Intrinsics.checkNotNullParameter(url, "url");
            ExamDisclaimerDialog examDisclaimerDialog = new ExamDisclaimerDialog();
            Bundle bundle = new Bundle();
            bundle.putString("amount", amount);
            bundle.putString("fixed", fixedAmount);
            bundle.putString("fine", fine);
            bundle.putString("tot", total);
            bundle.putString("url", url);
            bundle.putString(ExamDisclaimerDialogKt.ARG_DISCLAIMER_TEXT, disclaimerText);
            bundle.putParcelableArrayList("fixed_heads", fixedHeads);
            examDisclaimerDialog.setArguments(bundle);
            return examDisclaimerDialog;
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        ArrayList<ExamPay> parcelableArrayList;
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.amount = arguments.getString("amount");
            this.fixedAmount = arguments.getString("fixed");
            this.fine = arguments.getString("fine");
            this.total = arguments.getString("tot");
            String string = arguments.getString("url");
            if (string == null) {
                string = "";
            }
            this.url = string;
            this.disclaimerText = arguments.getString(ExamDisclaimerDialogKt.ARG_DISCLAIMER_TEXT);
            if (Build.VERSION.SDK_INT >= 33) {
                parcelableArrayList = arguments.getParcelableArrayList("fixed_heads", ExamPay.class);
            } else {
                parcelableArrayList = arguments.getParcelableArrayList("fixed_heads");
            }
            this.fixedHeads = parcelableArrayList;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = DialogExamDisclaimerBinding.inflate(inflater, container, false);
        DialogExamDisclaimerBinding dialogExamDisclaimerBinding = get_binding();
        if (dialogExamDisclaimerBinding != null) {
            dialogExamDisclaimerBinding.setLifecycleOwner(getViewLifecycleOwner());
        }
        DialogExamDisclaimerBinding dialogExamDisclaimerBinding2 = get_binding();
        if (dialogExamDisclaimerBinding2 != null) {
            return dialogExamDisclaimerBinding2.getRoot();
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setUp();
    }

    @Override // in.etuwa.app.ui.base.BaseDialog
    protected void setUp() {
        String string;
        TextView textView;
        CheckBox checkBox;
        String string2 = getString(R.string.exam_disclaimer_title);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(R.string.exam_disclaimer_title)");
        String str = this.disclaimerText;
        if (!(str == null || StringsKt.isBlank(str))) {
            string = this.disclaimerText;
            Intrinsics.checkNotNull(string);
        } else {
            string = getString(R.string.exam_disclaimer_content);
            Intrinsics.checkNotNullExpressionValue(string, "{\n            getString(…laimer_content)\n        }");
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string2 + string);
        spannableStringBuilder.setSpan(new StyleSpan(1), 0, string2.length(), 33);
        DialogExamDisclaimerBinding dialogExamDisclaimerBinding = get_binding();
        TextView textView2 = dialogExamDisclaimerBinding != null ? dialogExamDisclaimerBinding.tvDisclaimerContent : null;
        if (textView2 != null) {
            textView2.setText(spannableStringBuilder);
        }
        DialogExamDisclaimerBinding dialogExamDisclaimerBinding2 = get_binding();
        if (dialogExamDisclaimerBinding2 != null && (checkBox = dialogExamDisclaimerBinding2.cbAgree) != null) {
            checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: in.etuwa.app.ui.examregistration.examsubjects.disclaimer.ExamDisclaimerDialog$$ExternalSyntheticLambda0
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    ExamDisclaimerDialog.setUp$lambda$1(this.f$0, compoundButton, z);
                }
            });
        }
        DialogExamDisclaimerBinding dialogExamDisclaimerBinding3 = get_binding();
        if (dialogExamDisclaimerBinding3 == null || (textView = dialogExamDisclaimerBinding3.btnNext) == null) {
            return;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.examregistration.examsubjects.disclaimer.ExamDisclaimerDialog$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ExamDisclaimerDialog.setUp$lambda$2(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUp$lambda$1(ExamDisclaimerDialog this$0, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(compoundButton, "<anonymous parameter 0>");
        DialogExamDisclaimerBinding dialogExamDisclaimerBinding = this$0.get_binding();
        TextView textView = dialogExamDisclaimerBinding != null ? dialogExamDisclaimerBinding.btnNext : null;
        if (textView == null) {
            return;
        }
        textView.setEnabled(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUp$lambda$2(ExamDisclaimerDialog this$0, View view) {
        CheckBox checkBox;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DialogExamDisclaimerBinding dialogExamDisclaimerBinding = this$0.get_binding();
        boolean z = false;
        if (dialogExamDisclaimerBinding != null && (checkBox = dialogExamDisclaimerBinding.cbAgree) != null && checkBox.isChecked()) {
            z = true;
        }
        if (z) {
            ExamDisclaimerListener examDisclaimerListener = this$0.listener;
            this$0.dismiss();
            if (examDisclaimerListener != null) {
                String str = this$0.amount;
                String str2 = str == null ? "" : str;
                String str3 = this$0.fixedAmount;
                String str4 = str3 == null ? "" : str3;
                String str5 = this$0.fine;
                String str6 = str5 == null ? "" : str5;
                String str7 = this$0.total;
                examDisclaimerListener.onDisclaimerAgreed(str2, str4, str6, str7 == null ? "" : str7, this$0.url, this$0.fixedHeads);
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.listener = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this._binding = null;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        this._binding = null;
    }

    public final void setDisclaimerListener(ExamDisclaimerListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }
}