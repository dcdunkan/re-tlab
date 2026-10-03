package in.etuwa.app.ui.hostel.tkmhostel.receipt;

import android.content.ComponentCallbacks;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.itextpdf.svg.SvgConstants;
import in.etuwa.app.data.model.hostel.receipt.HostelReceiptResponse;
import in.etuwa.app.databinding.FragmentHostelReceiptBinding;
import in.etuwa.app.ui.base.BaseFragment;
import in.etuwa.app.utils.RecycleExtKt;
import in.etuwa.app.utils.Resource;
import in.etuwa.app.utils.Status;
import in.etuwa.app.utils.ToastExtKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.androidx.viewmodel.ext.android.GetViewModelFactoryKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: TkmReceiptFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class TkmReceiptFragment extends BaseFragment implements TkmReceiptAdapter.CallBack {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private FragmentHostelReceiptBinding _binding;

    /* JADX INFO: renamed from: adapter$delegate, reason: from kotlin metadata */
    private final Lazy adapter;

    /* JADX INFO: renamed from: tkmReceiptViewModel$delegate, reason: from kotlin metadata */
    private final Lazy tkmReceiptViewModel;

    /* JADX INFO: compiled from: TkmReceiptFragment.kt */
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
    public static final TkmReceiptFragment newInstance() {
        return INSTANCE.newInstance();
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void hideProgress() {
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void showProgress() {
    }

    public final void showToast(View view, String messageRes) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(messageRes, "messageRes");
    }

    public TkmReceiptFragment() {
        final TkmReceiptFragment tkmReceiptFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: in.etuwa.app.ui.hostel.tkmhostel.receipt.TkmReceiptFragment$special$$inlined$viewModel$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return tkmReceiptFragment;
            }
        };
        final Scope koinScope = AndroidKoinScopeExtKt.getKoinScope(tkmReceiptFragment);
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.tkmReceiptViewModel = FragmentViewModelLazyKt.createViewModelLazy(tkmReceiptFragment, Reflection.getOrCreateKotlinClass(TkmReceiptViewModel.class), new Function0<ViewModelStore>() { // from class: in.etuwa.app.ui.hostel.tkmhostel.receipt.TkmReceiptFragment$special$$inlined$viewModel$default$3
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
        }, new Function0<ViewModelProvider.Factory>() { // from class: in.etuwa.app.ui.hostel.tkmhostel.receipt.TkmReceiptFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return GetViewModelFactoryKt.getViewModelFactory((ViewModelStoreOwner) function0.invoke(), Reflection.getOrCreateKotlinClass(TkmReceiptViewModel.class), qualifier, b, null, koinScope);
            }
        });
        final TkmReceiptFragment tkmReceiptFragment2 = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b2 = 0 == true ? 1 : 0;
        final byte b3 = 0 == true ? 1 : 0;
        this.adapter = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<TkmReceiptAdapter>() { // from class: in.etuwa.app.ui.hostel.tkmhostel.receipt.TkmReceiptFragment$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.ui.hostel.tkmhostel.receipt.TkmReceiptAdapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final TkmReceiptAdapter invoke() {
                ComponentCallbacks componentCallbacks = tkmReceiptFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(TkmReceiptAdapter.class), b2, b3);
            }
        });
    }

    private final TkmReceiptViewModel getTkmReceiptViewModel() {
        return (TkmReceiptViewModel) this.tkmReceiptViewModel.getValue();
    }

    private final TkmReceiptAdapter getAdapter() {
        return (TkmReceiptAdapter) this.adapter.getValue();
    }

    /* JADX INFO: renamed from: getBinding, reason: from getter */
    private final FragmentHostelReceiptBinding get_binding() {
        return this._binding;
    }

    /* JADX INFO: compiled from: TkmReceiptFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lin/etuwa/app/ui/hostel/tkmhostel/receipt/TkmReceiptFragment$Companion;", "", "()V", "newInstance", "Lin/etuwa/app/ui/hostel/tkmhostel/receipt/TkmReceiptFragment;", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final TkmReceiptFragment newInstance() {
            return new TkmReceiptFragment();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = FragmentHostelReceiptBinding.inflate(inflater, container, false);
        FragmentHostelReceiptBinding fragmentHostelReceiptBinding = get_binding();
        if (fragmentHostelReceiptBinding != null) {
            fragmentHostelReceiptBinding.setTkmReceiptViewModel(getTkmReceiptViewModel());
        }
        FragmentHostelReceiptBinding fragmentHostelReceiptBinding2 = get_binding();
        if (fragmentHostelReceiptBinding2 != null) {
            fragmentHostelReceiptBinding2.setLifecycleOwner(getViewLifecycleOwner());
        }
        FragmentHostelReceiptBinding fragmentHostelReceiptBinding3 = get_binding();
        if (fragmentHostelReceiptBinding3 != null) {
            return fragmentHostelReceiptBinding3.getRoot();
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setUp();
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void setUp() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setTitle("Hostel Receipt");
        }
        hideBaseView();
        FragmentHostelReceiptBinding fragmentHostelReceiptBinding = get_binding();
        RecyclerView recyclerView = fragmentHostelReceiptBinding != null ? fragmentHostelReceiptBinding.rvFeeReceipt : null;
        if (recyclerView != null) {
            recyclerView.setAdapter(getAdapter());
        }
        getAdapter().setCallBack(this);
        listenResponse();
        getTkmReceiptViewModel().getHostelReceipt();
    }

    private final void listenResponse() {
        getTkmReceiptViewModel().getResponse().observe(getViewLifecycleOwner(), new Observer() { // from class: in.etuwa.app.ui.hostel.tkmhostel.receipt.TkmReceiptFragment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TkmReceiptFragment.listenResponse$lambda$1(this.f$0, (Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void listenResponse$lambda$1(TkmReceiptFragment this$0, Resource resource) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int i = WhenMappings.$EnumSwitchMapping$0[resource.getStatus().ordinal()];
        if (i == 1) {
            this$0.hideProgress();
            HostelReceiptResponse hostelReceiptResponse = (HostelReceiptResponse) resource.getData();
            if (hostelReceiptResponse != null) {
                this$0.showBaseView();
                this$0.getAdapter().addItems(hostelReceiptResponse.getReceipts());
                return;
            }
            return;
        }
        if (i == 2) {
            this$0.hideBaseView();
            this$0.showProgress();
            return;
        }
        if (i == 3) {
            this$0.hideProgress();
            this$0.showBaseView();
            return;
        }
        if (i != 4) {
            return;
        }
        this$0.hideProgress();
        this$0.showBaseView();
        FragmentHostelReceiptBinding fragmentHostelReceiptBinding = this$0.get_binding();
        if (fragmentHostelReceiptBinding == null || (recyclerView = fragmentHostelReceiptBinding.rvFeeReceipt) == null) {
            return;
        }
        String message = resource.getMessage();
        Intrinsics.checkNotNull(message);
        ToastExtKt.showErrorToast(recyclerView, message);
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void showBaseView() {
        RecyclerView recyclerView;
        FragmentHostelReceiptBinding fragmentHostelReceiptBinding = get_binding();
        if (fragmentHostelReceiptBinding == null || (recyclerView = fragmentHostelReceiptBinding.rvFeeReceipt) == null) {
            return;
        }
        RecycleExtKt.show(recyclerView);
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void hideBaseView() {
        RecyclerView recyclerView;
        FragmentHostelReceiptBinding fragmentHostelReceiptBinding = get_binding();
        if (fragmentHostelReceiptBinding == null || (recyclerView = fragmentHostelReceiptBinding.rvFeeReceipt) == null) {
            return;
        }
        RecycleExtKt.hide(recyclerView);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this._binding = null;
    }

    @Override // in.etuwa.app.ui.hostel.tkmhostel.receipt.TkmReceiptAdapter.CallBack
    public void receiptDownload(String url) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(url, "url");
        if (!Intrinsics.areEqual(url, "")) {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(url));
            startActivity(Intent.createChooser(intent, "Open With"));
        } else {
            FragmentHostelReceiptBinding fragmentHostelReceiptBinding = get_binding();
            if (fragmentHostelReceiptBinding == null || (recyclerView = fragmentHostelReceiptBinding.rvFeeReceipt) == null) {
                return;
            }
            showToast(recyclerView, "not available right now");
        }
    }
}