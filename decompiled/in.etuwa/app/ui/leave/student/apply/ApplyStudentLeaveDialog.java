package in.etuwa.app.ui.leave.student.apply;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.textfield.TextInputEditText;
import com.itextpdf.svg.SvgConstants;
import in.etuwa.app.R;
import in.etuwa.app.data.model.leave.student.ApplyStudentLeaveResponse;
import in.etuwa.app.databinding.DialogApplyStudentLeaveBinding;
import in.etuwa.app.ui.base.BaseDialog;
import in.etuwa.app.ui.leave.student.StudentLeaveAdapter;
import in.etuwa.app.utils.Resource;
import in.etuwa.app.utils.Status;
import in.etuwa.app.utils.ToastExtKt;
import java.util.Arrays;
import java.util.Calendar;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.androidx.viewmodel.ext.android.GetViewModelFactoryKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: ApplyStudentLeaveDialog.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ApplyStudentLeaveDialog extends BaseDialog {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private DialogApplyStudentLeaveBinding _binding;

    /* JADX INFO: renamed from: applyStudentLeaveViewModel$delegate, reason: from kotlin metadata */
    private final Lazy applyStudentLeaveViewModel;
    private AddStudentLeaveCallBack listener;
    private String selectedEndDate;
    private String selectedStartDate;

    /* JADX INFO: compiled from: ApplyStudentLeaveDialog.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lin/etuwa/app/ui/leave/student/apply/ApplyStudentLeaveDialog$AddStudentLeaveCallBack;", "", "onDismiss", "", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface AddStudentLeaveCallBack {
        void onDismiss();
    }

    /* JADX INFO: compiled from: ApplyStudentLeaveDialog.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Status.values().length];
            try {
                iArr[Status.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Status.LOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Status.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Status.EXCEPTION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @JvmStatic
    public static final ApplyStudentLeaveDialog newInstance() {
        return INSTANCE.newInstance();
    }

    public ApplyStudentLeaveDialog() {
        final ApplyStudentLeaveDialog applyStudentLeaveDialog = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: in.etuwa.app.ui.leave.student.apply.ApplyStudentLeaveDialog$special$$inlined$viewModel$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return applyStudentLeaveDialog;
            }
        };
        final Scope koinScope = AndroidKoinScopeExtKt.getKoinScope(applyStudentLeaveDialog);
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.applyStudentLeaveViewModel = FragmentViewModelLazyKt.createViewModelLazy(applyStudentLeaveDialog, Reflection.getOrCreateKotlinClass(ApplyStudentLeaveViewModel.class), new Function0<ViewModelStore>() { // from class: in.etuwa.app.ui.leave.student.apply.ApplyStudentLeaveDialog$special$$inlined$viewModel$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = ((ViewModelStoreOwner) function0.invoke()).getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "ownerProducer().viewModelStore");
                return viewModelStore;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: in.etuwa.app.ui.leave.student.apply.ApplyStudentLeaveDialog$special$$inlined$viewModel$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return GetViewModelFactoryKt.getViewModelFactory((ViewModelStoreOwner) function0.invoke(), Reflection.getOrCreateKotlinClass(ApplyStudentLeaveViewModel.class), qualifier, b, null, koinScope);
            }
        });
        this.selectedStartDate = "";
        this.selectedEndDate = "";
    }

    private final ApplyStudentLeaveViewModel getApplyStudentLeaveViewModel() {
        return (ApplyStudentLeaveViewModel) this.applyStudentLeaveViewModel.getValue();
    }

    /* JADX INFO: renamed from: getBinding, reason: from getter */
    private final DialogApplyStudentLeaveBinding get_binding() {
        return this._binding;
    }

    /* JADX INFO: compiled from: ApplyStudentLeaveDialog.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lin/etuwa/app/ui/leave/student/apply/ApplyStudentLeaveDialog$Companion;", "", "()V", "newInstance", "Lin/etuwa/app/ui/leave/student/apply/ApplyStudentLeaveDialog;", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final ApplyStudentLeaveDialog newInstance() {
            return new ApplyStudentLeaveDialog();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = DialogApplyStudentLeaveBinding.inflate(inflater, container, false);
        DialogApplyStudentLeaveBinding dialogApplyStudentLeaveBinding = get_binding();
        if (dialogApplyStudentLeaveBinding != null) {
            dialogApplyStudentLeaveBinding.setApplyStudentLeaveViewModel(getApplyStudentLeaveViewModel());
        }
        DialogApplyStudentLeaveBinding dialogApplyStudentLeaveBinding2 = get_binding();
        if (dialogApplyStudentLeaveBinding2 != null) {
            dialogApplyStudentLeaveBinding2.setLifecycleOwner(this);
        }
        DialogApplyStudentLeaveBinding dialogApplyStudentLeaveBinding3 = get_binding();
        if (dialogApplyStudentLeaveBinding3 != null) {
            return dialogApplyStudentLeaveBinding3.getRoot();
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
        TextView textView;
        TextView textView2;
        TextView textView3;
        Calendar calendar = Calendar.getInstance();
        final int i = calendar.get(1);
        final int i2 = calendar.get(2);
        final int i3 = calendar.get(5);
        listenResponse();
        DialogApplyStudentLeaveBinding dialogApplyStudentLeaveBinding = get_binding();
        if (dialogApplyStudentLeaveBinding != null && (textView3 = dialogApplyStudentLeaveBinding.fromDate) != null) {
            textView3.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.leave.student.apply.ApplyStudentLeaveDialog$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ApplyStudentLeaveDialog.setUp$lambda$1(this.f$0, i, i2, i3, view);
                }
            });
        }
        DialogApplyStudentLeaveBinding dialogApplyStudentLeaveBinding2 = get_binding();
        if (dialogApplyStudentLeaveBinding2 != null && (textView2 = dialogApplyStudentLeaveBinding2.toDate) != null) {
            textView2.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.leave.student.apply.ApplyStudentLeaveDialog$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ApplyStudentLeaveDialog.setUp$lambda$3(this.f$0, i, i2, i3, view);
                }
            });
        }
        DialogApplyStudentLeaveBinding dialogApplyStudentLeaveBinding3 = get_binding();
        if (dialogApplyStudentLeaveBinding3 == null || (textView = dialogApplyStudentLeaveBinding3.applyBtn) == null) {
            return;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.leave.student.apply.ApplyStudentLeaveDialog$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ApplyStudentLeaveDialog.setUp$lambda$4(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUp$lambda$1(final ApplyStudentLeaveDialog this$0, int i, int i2, int i3, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        new DatePickerDialog(this$0.requireContext(), new DatePickerDialog.OnDateSetListener() { // from class: in.etuwa.app.ui.leave.student.apply.ApplyStudentLeaveDialog$$ExternalSyntheticLambda4
            @Override // android.app.DatePickerDialog.OnDateSetListener
            public final void onDateSet(DatePicker datePicker, int i4, int i5, int i6) {
                ApplyStudentLeaveDialog.setUp$lambda$1$lambda$0(this.f$0, datePicker, i4, i5, i6);
            }
        }, i, i2, i3).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUp$lambda$1$lambda$0(ApplyStudentLeaveDialog this$0, DatePicker datePicker, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%04d-%02d-%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i), Integer.valueOf(i2 + 1), Integer.valueOf(i3)}, 3));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        this$0.selectedStartDate = str;
        DialogApplyStudentLeaveBinding dialogApplyStudentLeaveBinding = this$0.get_binding();
        TextView textView = dialogApplyStudentLeaveBinding != null ? dialogApplyStudentLeaveBinding.fromDate : null;
        if (textView == null) {
            return;
        }
        textView.setText(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUp$lambda$3(final ApplyStudentLeaveDialog this$0, int i, int i2, int i3, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        new DatePickerDialog(this$0.requireContext(), new DatePickerDialog.OnDateSetListener() { // from class: in.etuwa.app.ui.leave.student.apply.ApplyStudentLeaveDialog$$ExternalSyntheticLambda5
            @Override // android.app.DatePickerDialog.OnDateSetListener
            public final void onDateSet(DatePicker datePicker, int i4, int i5, int i6) {
                ApplyStudentLeaveDialog.setUp$lambda$3$lambda$2(this.f$0, datePicker, i4, i5, i6);
            }
        }, i, i2, i3).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUp$lambda$3$lambda$2(ApplyStudentLeaveDialog this$0, DatePicker datePicker, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%04d-%02d-%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i), Integer.valueOf(i2 + 1), Integer.valueOf(i3)}, 3));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        this$0.selectedEndDate = str;
        DialogApplyStudentLeaveBinding dialogApplyStudentLeaveBinding = this$0.get_binding();
        TextView textView = dialogApplyStudentLeaveBinding != null ? dialogApplyStudentLeaveBinding.toDate : null;
        if (textView == null) {
            return;
        }
        textView.setText(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUp$lambda$4(ApplyStudentLeaveDialog this$0, View view) {
        String str;
        RadioButton radioButton;
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        LinearLayout linearLayout3;
        RadioButton radioButton2;
        TextInputEditText textInputEditText;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DialogApplyStudentLeaveBinding dialogApplyStudentLeaveBinding = this$0.get_binding();
        String string = StringsKt.trim((CharSequence) String.valueOf((dialogApplyStudentLeaveBinding == null || (textInputEditText = dialogApplyStudentLeaveBinding.etReason) == null) ? null : textInputEditText.getText())).toString();
        DialogApplyStudentLeaveBinding dialogApplyStudentLeaveBinding2 = this$0.get_binding();
        if ((dialogApplyStudentLeaveBinding2 == null || (radioButton2 = dialogApplyStudentLeaveBinding2.rbAdvanceLeave) == null || !radioButton2.isChecked()) ? false : true) {
            str = StudentLeaveAdapter.LEAVE_TYPE_ADVANCE;
        } else {
            DialogApplyStudentLeaveBinding dialogApplyStudentLeaveBinding3 = this$0.get_binding();
            str = dialogApplyStudentLeaveBinding3 != null && (radioButton = dialogApplyStudentLeaveBinding3.rbNormalLeave) != null && radioButton.isChecked() ? "2" : "";
        }
        if (string.length() == 0) {
            DialogApplyStudentLeaveBinding dialogApplyStudentLeaveBinding4 = this$0.get_binding();
            if (dialogApplyStudentLeaveBinding4 == null || (linearLayout3 = dialogApplyStudentLeaveBinding4.applyCard) == null) {
                return;
            }
            String string2 = this$0.getString(R.string.error_reason);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(R.string.error_reason)");
            ToastExtKt.showInfoToast(linearLayout3, string2);
            return;
        }
        if (!(this$0.selectedStartDate.length() == 0)) {
            if (!(this$0.selectedEndDate.length() == 0)) {
                if (str.length() == 0) {
                    DialogApplyStudentLeaveBinding dialogApplyStudentLeaveBinding5 = this$0.get_binding();
                    if (dialogApplyStudentLeaveBinding5 == null || (linearLayout2 = dialogApplyStudentLeaveBinding5.applyCard) == null) {
                        return;
                    }
                    String string3 = this$0.getString(R.string.error_select_leave_type);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(R.string.error_select_leave_type)");
                    ToastExtKt.showInfoToast(linearLayout2, string3);
                    return;
                }
                this$0.setCancelable(false);
                this$0.getApplyStudentLeaveViewModel().applyLeave(this$0.selectedStartDate, this$0.selectedEndDate, string, str);
                return;
            }
        }
        DialogApplyStudentLeaveBinding dialogApplyStudentLeaveBinding6 = this$0.get_binding();
        if (dialogApplyStudentLeaveBinding6 == null || (linearLayout = dialogApplyStudentLeaveBinding6.applyCard) == null) {
            return;
        }
        String string4 = this$0.getString(R.string.error_choose_dates);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(R.string.error_choose_dates)");
        ToastExtKt.showInfoToast(linearLayout, string4);
    }

    private final void listenResponse() {
        getApplyStudentLeaveViewModel().getResponse().observe(getViewLifecycleOwner(), new Observer() { // from class: in.etuwa.app.ui.leave.student.apply.ApplyStudentLeaveDialog$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ApplyStudentLeaveDialog.listenResponse$lambda$6(this.f$0, (Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void listenResponse$lambda$6(ApplyStudentLeaveDialog this$0, Resource resource) {
        LinearLayout applyCard;
        LinearLayout applyCard2;
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int i = WhenMappings.$EnumSwitchMapping$0[resource.getStatus().ordinal()];
        if (i != 1) {
            if (i == 2) {
                this$0.showProgress();
                return;
            }
            if (i == 3) {
                this$0.hideProgress();
                this$0.setCancelable(true);
                DialogApplyStudentLeaveBinding dialogApplyStudentLeaveBinding = this$0.get_binding();
                if (dialogApplyStudentLeaveBinding == null || (linearLayout = dialogApplyStudentLeaveBinding.applyCard) == null) {
                    return;
                }
                ToastExtKt.showErrorToast(linearLayout, "Error occurred. Please try again.");
                return;
            }
            if (i != 4) {
                return;
            }
            this$0.hideProgress();
            this$0.setCancelable(true);
            DialogApplyStudentLeaveBinding dialogApplyStudentLeaveBinding2 = this$0.get_binding();
            if (dialogApplyStudentLeaveBinding2 == null || (linearLayout2 = dialogApplyStudentLeaveBinding2.applyCard) == null) {
                return;
            }
            LinearLayout linearLayout3 = linearLayout2;
            String message = resource.getMessage();
            if (message == null) {
                message = "Something went wrong!";
            }
            ToastExtKt.showErrorToast(linearLayout3, message);
            return;
        }
        this$0.hideProgress();
        ApplyStudentLeaveResponse applyStudentLeaveResponse = (ApplyStudentLeaveResponse) resource.getData();
        if (applyStudentLeaveResponse != null) {
            if (applyStudentLeaveResponse.getSuccess()) {
                DialogApplyStudentLeaveBinding dialogApplyStudentLeaveBinding3 = this$0.get_binding();
                if (dialogApplyStudentLeaveBinding3 != null && (applyCard2 = dialogApplyStudentLeaveBinding3.applyCard) != null) {
                    Intrinsics.checkNotNullExpressionValue(applyCard2, "applyCard");
                    LinearLayout linearLayout4 = applyCard2;
                    String message2 = applyStudentLeaveResponse.getMessage();
                    if (message2 == null) {
                        message2 = "Leave applied successfully";
                    }
                    ToastExtKt.showSuccessToast(linearLayout4, message2);
                }
                AddStudentLeaveCallBack addStudentLeaveCallBack = this$0.listener;
                if (addStudentLeaveCallBack != null) {
                    addStudentLeaveCallBack.onDismiss();
                }
                this$0.dismiss();
                return;
            }
            String errorMessage = applyStudentLeaveResponse.getErrorMessage();
            DialogApplyStudentLeaveBinding dialogApplyStudentLeaveBinding4 = this$0.get_binding();
            if (dialogApplyStudentLeaveBinding4 != null && (applyCard = dialogApplyStudentLeaveBinding4.applyCard) != null) {
                Intrinsics.checkNotNullExpressionValue(applyCard, "applyCard");
                ToastExtKt.showErrorToast(applyCard, errorMessage);
            }
            this$0.setCancelable(true);
        }
    }

    public final void setAddStudentLeaveCallBack(AddStudentLeaveCallBack callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.listener = callBack;
    }

    @Override // in.etuwa.app.ui.base.BaseDialog
    protected void showProgress() {
        DialogApplyStudentLeaveBinding dialogApplyStudentLeaveBinding = get_binding();
        ProgressBar progressBar = dialogApplyStudentLeaveBinding != null ? dialogApplyStudentLeaveBinding.loader : null;
        if (progressBar != null) {
            progressBar.setVisibility(0);
        }
        DialogApplyStudentLeaveBinding dialogApplyStudentLeaveBinding2 = get_binding();
        LinearLayout linearLayout = dialogApplyStudentLeaveBinding2 != null ? dialogApplyStudentLeaveBinding2.applyCard : null;
        if (linearLayout == null) {
            return;
        }
        linearLayout.setVisibility(8);
    }

    @Override // in.etuwa.app.ui.base.BaseDialog
    protected void hideProgress() {
        DialogApplyStudentLeaveBinding dialogApplyStudentLeaveBinding = get_binding();
        ProgressBar progressBar = dialogApplyStudentLeaveBinding != null ? dialogApplyStudentLeaveBinding.loader : null;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        DialogApplyStudentLeaveBinding dialogApplyStudentLeaveBinding2 = get_binding();
        LinearLayout linearLayout = dialogApplyStudentLeaveBinding2 != null ? dialogApplyStudentLeaveBinding2.applyCard : null;
        if (linearLayout == null) {
            return;
        }
        linearLayout.setVisibility(0);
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
}