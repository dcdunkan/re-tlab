package in.etuwa.app.ui.feenewengineer.payment.feeconfirmdialog;

import android.content.ComponentCallbacks;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.itextpdf.svg.SvgConstants;
import in.etuwa.app.data.preference.SharedPrefManager;
import in.etuwa.app.databinding.DialogFeeConfirmBinding;
import in.etuwa.app.ui.base.BaseDialog;
import in.etuwa.app.ui.feenewengineer.payment.FeeEngineerFragment;
import in.etuwa.app.ui.fees.FeeMainNewFragment;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.androidx.viewmodel.ext.android.GetViewModelFactoryKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: FeeConfirmDialog.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class FeeConfirmDialog extends BaseDialog {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private DialogFeeConfirmBinding _binding;
    private Function0<Unit> dismissListener;

    /* JADX INFO: renamed from: feeConfirmViewModel$delegate, reason: from kotlin metadata */
    private final Lazy feeConfirmViewModel;
    private String fine;
    private FeeDetailListner listener;

    /* JADX INFO: renamed from: preference$delegate, reason: from kotlin metadata */
    private final Lazy preference;
    private String subTotal;
    private String total;
    private String url;

    /* JADX INFO: compiled from: FeeConfirmDialog.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007"}, d2 = {"Lin/etuwa/app/ui/feenewengineer/payment/feeconfirmdialog/FeeConfirmDialog$FeeDetailListner;", "", "dismiss", "", "openPaymentPage", "url", "", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface FeeDetailListner {
        void dismiss();

        void openPaymentPage(String url);
    }

    @JvmStatic
    public static final FeeConfirmDialog newInstance(String str, String str2, String str3, String str4) {
        return INSTANCE.newInstance(str, str2, str3, str4);
    }

    @Override // in.etuwa.app.ui.base.BaseDialog
    protected void hideProgress() {
    }

    @Override // in.etuwa.app.ui.base.BaseDialog
    protected void showProgress() {
    }

    public FeeConfirmDialog() {
        final FeeConfirmDialog feeConfirmDialog = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: in.etuwa.app.ui.feenewengineer.payment.feeconfirmdialog.FeeConfirmDialog$special$$inlined$viewModel$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return feeConfirmDialog;
            }
        };
        final Scope koinScope = AndroidKoinScopeExtKt.getKoinScope(feeConfirmDialog);
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.feeConfirmViewModel = FragmentViewModelLazyKt.createViewModelLazy(feeConfirmDialog, Reflection.getOrCreateKotlinClass(FeeConfirmViewModel.class), new Function0<ViewModelStore>() { // from class: in.etuwa.app.ui.feenewengineer.payment.feeconfirmdialog.FeeConfirmDialog$special$$inlined$viewModel$default$3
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
        }, new Function0<ViewModelProvider.Factory>() { // from class: in.etuwa.app.ui.feenewengineer.payment.feeconfirmdialog.FeeConfirmDialog$special$$inlined$viewModel$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return GetViewModelFactoryKt.getViewModelFactory((ViewModelStoreOwner) function0.invoke(), Reflection.getOrCreateKotlinClass(FeeConfirmViewModel.class), qualifier, b, null, koinScope);
            }
        });
        final FeeConfirmDialog feeConfirmDialog2 = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b2 = 0 == true ? 1 : 0;
        final byte b3 = 0 == true ? 1 : 0;
        this.preference = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<SharedPrefManager>() { // from class: in.etuwa.app.ui.feenewengineer.payment.feeconfirmdialog.FeeConfirmDialog$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.data.preference.SharedPrefManager, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final SharedPrefManager invoke() {
                ComponentCallbacks componentCallbacks = feeConfirmDialog2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(SharedPrefManager.class), b2, b3);
            }
        });
    }

    private final FeeConfirmViewModel getFeeConfirmViewModel() {
        return (FeeConfirmViewModel) this.feeConfirmViewModel.getValue();
    }

    /* JADX INFO: renamed from: getBinding, reason: from getter */
    private final DialogFeeConfirmBinding get_binding() {
        return this._binding;
    }

    private final SharedPrefManager getPreference() {
        return (SharedPrefManager) this.preference.getValue();
    }

    public final String getSubTotal() {
        return this.subTotal;
    }

    public final void setSubTotal(String str) {
        this.subTotal = str;
    }

    public final String getFine() {
        return this.fine;
    }

    public final void setFine(String str) {
        this.fine = str;
    }

    public final String getTotal() {
        return this.total;
    }

    public final void setTotal(String str) {
        this.total = str;
    }

    public final String getUrl() {
        return this.url;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public final Function0<Unit> getDismissListener() {
        return this.dismissListener;
    }

    public final void setDismissListener(Function0<Unit> function0) {
        this.dismissListener = function0;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        Function0<Unit> function0 = this.dismissListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX INFO: compiled from: FeeConfirmDialog.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0007¨\u0006\n"}, d2 = {"Lin/etuwa/app/ui/feenewengineer/payment/feeconfirmdialog/FeeConfirmDialog$Companion;", "", "()V", "newInstance", "Lin/etuwa/app/ui/feenewengineer/payment/feeconfirmdialog/FeeConfirmDialog;", "subTotal", "", "fine", FeeConfirmDialogKt.ARG_TOTAL, "url", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final FeeConfirmDialog newInstance(String subTotal, String fine, String total, String url) {
            Intrinsics.checkNotNullParameter(subTotal, "subTotal");
            Intrinsics.checkNotNullParameter(fine, "fine");
            Intrinsics.checkNotNullParameter(total, "total");
            Intrinsics.checkNotNullParameter(url, "url");
            FeeConfirmDialog feeConfirmDialog = new FeeConfirmDialog();
            Bundle bundle = new Bundle();
            bundle.putString(FeeConfirmDialogKt.ARG_SUB_TOTAL, subTotal);
            bundle.putString("fine", fine);
            bundle.putString(FeeConfirmDialogKt.ARG_TOTAL, total);
            bundle.putString("url", url);
            feeConfirmDialog.setArguments(bundle);
            return feeConfirmDialog;
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.subTotal = arguments.getString(FeeConfirmDialogKt.ARG_SUB_TOTAL);
            this.fine = arguments.getString("fine");
            this.total = arguments.getString(FeeConfirmDialogKt.ARG_TOTAL);
            this.url = arguments.getString("url");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = DialogFeeConfirmBinding.inflate(inflater, container, false);
        DialogFeeConfirmBinding dialogFeeConfirmBinding = get_binding();
        if (dialogFeeConfirmBinding != null) {
            dialogFeeConfirmBinding.setFeeConfirmViewModel(getFeeConfirmViewModel());
        }
        DialogFeeConfirmBinding dialogFeeConfirmBinding2 = get_binding();
        if (dialogFeeConfirmBinding2 != null) {
            dialogFeeConfirmBinding2.setLifecycleOwner(getViewLifecycleOwner());
        }
        DialogFeeConfirmBinding dialogFeeConfirmBinding3 = get_binding();
        if (dialogFeeConfirmBinding3 != null) {
            return dialogFeeConfirmBinding3.getRoot();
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
        DialogFeeConfirmBinding dialogFeeConfirmBinding = get_binding();
        TextView textView2 = dialogFeeConfirmBinding != null ? dialogFeeConfirmBinding.subTotal : null;
        if (textView2 != null) {
            textView2.setText(this.subTotal);
        }
        DialogFeeConfirmBinding dialogFeeConfirmBinding2 = get_binding();
        TextView textView3 = dialogFeeConfirmBinding2 != null ? dialogFeeConfirmBinding2.fine : null;
        if (textView3 != null) {
            textView3.setText(this.fine);
        }
        DialogFeeConfirmBinding dialogFeeConfirmBinding3 = get_binding();
        TextView textView4 = dialogFeeConfirmBinding3 != null ? dialogFeeConfirmBinding3.totalAmount : null;
        if (textView4 != null) {
            textView4.setText(this.total);
        }
        DialogFeeConfirmBinding dialogFeeConfirmBinding4 = get_binding();
        if (dialogFeeConfirmBinding4 == null || (textView = dialogFeeConfirmBinding4.payConfirmBtn) == null) {
            return;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.feenewengineer.payment.feeconfirmdialog.FeeConfirmDialog$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FeeConfirmDialog.setUp$lambda$1(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUp$lambda$1(FeeConfirmDialog this$0, View view) {
        FeeDetailListner feeDetailListner;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (Intrinsics.areEqual(this$0.url, "") || (feeDetailListner = this$0.listener) == null) {
            return;
        }
        String str = this$0.url;
        Intrinsics.checkNotNull(str);
        feeDetailListner.openPaymentPage(str);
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

    public final void setCallBack(FeeEngineerFragment context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.listener = context;
    }

    public final void setNewCallBack(FeeMainNewFragment context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.listener = context;
    }
}