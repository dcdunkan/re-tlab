package in.etuwa.app.ui.subjectregistration;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.messaging.Constants;
import com.itextpdf.styledxmlparser.css.CommonCssConstants;
import com.itextpdf.svg.SvgConstants;
import in.etuwa.app.data.model.subjectregistration.SubjectRegistrationResponse;
import in.etuwa.app.data.preference.SharedPrefManager;
import in.etuwa.app.databinding.FragmentSubjectRegistrationBinding;
import in.etuwa.app.helper.MainCallBackListener;
import in.etuwa.app.ui.base.BaseFragment;
import in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog;
import in.etuwa.app.ui.subjectregistration.applywithpreference.ApplyPreferenceSubRegDialog;
import in.etuwa.app.ui.subjectregistration.statusview.SubjectRegStatusDialog;
import in.etuwa.app.ui.subjectregistration.view.ViewSubjectRegistrationDialog;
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

/* JADX INFO: compiled from: SubjectRegistrationFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class SubjectRegistrationFragment extends BaseFragment implements SubjectRegistrationAdapter.RegListCallBack, ViewSubjectRegistrationDialog.RegisterListener, ApplySubjectRegistrationDialog.RegisterListener, ApplyPreferenceSubRegDialog.AddPublicationListener, SubjectRegStatusDialog.RegisterListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private FragmentSubjectRegistrationBinding _binding;

    /* JADX INFO: renamed from: adapter$delegate, reason: from kotlin metadata */
    private final Lazy adapter;
    private String error;
    private MainCallBackListener listener;

    /* JADX INFO: renamed from: preference$delegate, reason: from kotlin metadata */
    private final Lazy preference;

    /* JADX INFO: renamed from: subjectRegistrationViewModel$delegate, reason: from kotlin metadata */
    private final Lazy subjectRegistrationViewModel;

    /* JADX INFO: compiled from: SubjectRegistrationFragment.kt */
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
    public static final SubjectRegistrationFragment newInstance() {
        return INSTANCE.newInstance();
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void hideBaseView() {
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void hideProgress() {
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void showProgress() {
    }

    public SubjectRegistrationFragment() {
        final SubjectRegistrationFragment subjectRegistrationFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: in.etuwa.app.ui.subjectregistration.SubjectRegistrationFragment$special$$inlined$viewModel$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return subjectRegistrationFragment;
            }
        };
        final Scope koinScope = AndroidKoinScopeExtKt.getKoinScope(subjectRegistrationFragment);
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.subjectRegistrationViewModel = FragmentViewModelLazyKt.createViewModelLazy(subjectRegistrationFragment, Reflection.getOrCreateKotlinClass(SubjectRegistrationViewModel.class), new Function0<ViewModelStore>() { // from class: in.etuwa.app.ui.subjectregistration.SubjectRegistrationFragment$special$$inlined$viewModel$default$3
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
        }, new Function0<ViewModelProvider.Factory>() { // from class: in.etuwa.app.ui.subjectregistration.SubjectRegistrationFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return GetViewModelFactoryKt.getViewModelFactory((ViewModelStoreOwner) function0.invoke(), Reflection.getOrCreateKotlinClass(SubjectRegistrationViewModel.class), qualifier, b, null, koinScope);
            }
        });
        final SubjectRegistrationFragment subjectRegistrationFragment2 = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b2 = 0 == true ? 1 : 0;
        final byte b3 = 0 == true ? 1 : 0;
        this.adapter = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<SubjectRegistrationAdapter>() { // from class: in.etuwa.app.ui.subjectregistration.SubjectRegistrationFragment$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.ui.subjectregistration.SubjectRegistrationAdapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final SubjectRegistrationAdapter invoke() {
                ComponentCallbacks componentCallbacks = subjectRegistrationFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(SubjectRegistrationAdapter.class), b2, b3);
            }
        });
        this.error = "";
        LazyThreadSafetyMode lazyThreadSafetyMode2 = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b4 = 0 == true ? 1 : 0;
        final byte b5 = 0 == true ? 1 : 0;
        this.preference = LazyKt.lazy(lazyThreadSafetyMode2, (Function0) new Function0<SharedPrefManager>() { // from class: in.etuwa.app.ui.subjectregistration.SubjectRegistrationFragment$special$$inlined$inject$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.data.preference.SharedPrefManager, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final SharedPrefManager invoke() {
                ComponentCallbacks componentCallbacks = subjectRegistrationFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(SharedPrefManager.class), b4, b5);
            }
        });
    }

    private final SubjectRegistrationViewModel getSubjectRegistrationViewModel() {
        return (SubjectRegistrationViewModel) this.subjectRegistrationViewModel.getValue();
    }

    private final SubjectRegistrationAdapter getAdapter() {
        return (SubjectRegistrationAdapter) this.adapter.getValue();
    }

    /* JADX INFO: renamed from: getBinding, reason: from getter */
    private final FragmentSubjectRegistrationBinding get_binding() {
        return this._binding;
    }

    private final SharedPrefManager getPreference() {
        return (SharedPrefManager) this.preference.getValue();
    }

    /* JADX INFO: compiled from: SubjectRegistrationFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lin/etuwa/app/ui/subjectregistration/SubjectRegistrationFragment$Companion;", "", "()V", "newInstance", "Lin/etuwa/app/ui/subjectregistration/SubjectRegistrationFragment;", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final SubjectRegistrationFragment newInstance() {
            return new SubjectRegistrationFragment();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = FragmentSubjectRegistrationBinding.inflate(inflater, container, false);
        FragmentSubjectRegistrationBinding fragmentSubjectRegistrationBinding = get_binding();
        if (fragmentSubjectRegistrationBinding != null) {
            fragmentSubjectRegistrationBinding.setSubjectRegistrationViewModel(getSubjectRegistrationViewModel());
        }
        FragmentSubjectRegistrationBinding fragmentSubjectRegistrationBinding2 = get_binding();
        if (fragmentSubjectRegistrationBinding2 != null) {
            fragmentSubjectRegistrationBinding2.setLifecycleOwner(getViewLifecycleOwner());
        }
        FragmentSubjectRegistrationBinding fragmentSubjectRegistrationBinding3 = get_binding();
        if (fragmentSubjectRegistrationBinding3 != null) {
            return fragmentSubjectRegistrationBinding3.getRoot();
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
        SwipeRefreshLayout swipeRefreshLayout;
        FloatingActionButton floatingActionButton;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setTitle("Subject Registration");
        }
        FragmentSubjectRegistrationBinding fragmentSubjectRegistrationBinding = get_binding();
        RecyclerView recyclerView = fragmentSubjectRegistrationBinding != null ? fragmentSubjectRegistrationBinding.rvRegList : null;
        if (recyclerView != null) {
            recyclerView.setAdapter(getAdapter());
        }
        getAdapter().setRegListCallBack(this);
        getSubjectRegistrationViewModel().getData();
        listenResponse();
        FragmentSubjectRegistrationBinding fragmentSubjectRegistrationBinding2 = get_binding();
        if (fragmentSubjectRegistrationBinding2 != null && (floatingActionButton = fragmentSubjectRegistrationBinding2.fabAddSubReg) != null) {
            floatingActionButton.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.subjectregistration.SubjectRegistrationFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SubjectRegistrationFragment.setUp$lambda$0(this.f$0, view);
                }
            });
        }
        FragmentSubjectRegistrationBinding fragmentSubjectRegistrationBinding3 = get_binding();
        if (fragmentSubjectRegistrationBinding3 == null || (swipeRefreshLayout = fragmentSubjectRegistrationBinding3.swipeLayout) == null) {
            return;
        }
        swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: in.etuwa.app.ui.subjectregistration.SubjectRegistrationFragment$$ExternalSyntheticLambda1
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                SubjectRegistrationFragment.setUp$lambda$1(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUp$lambda$0(SubjectRegistrationFragment this$0, View view) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (Intrinsics.areEqual(this$0.error, "")) {
            FragmentManager childFragmentManager = this$0.getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "childFragmentManager");
            ApplyPreferenceSubRegDialog applyPreferenceSubRegDialogNewInstance = ApplyPreferenceSubRegDialog.INSTANCE.newInstance("");
            applyPreferenceSubRegDialogNewInstance.setCallBack(this$0);
            applyPreferenceSubRegDialogNewInstance.show(childFragmentManager, (String) null);
            return;
        }
        FragmentSubjectRegistrationBinding fragmentSubjectRegistrationBinding = this$0.get_binding();
        if (fragmentSubjectRegistrationBinding == null || (recyclerView = fragmentSubjectRegistrationBinding.rvRegList) == null) {
            return;
        }
        ToastExtKt.showErrorToast(recyclerView, this$0.error);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUp$lambda$1(SubjectRegistrationFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getSubjectRegistrationViewModel().getData();
        FragmentSubjectRegistrationBinding fragmentSubjectRegistrationBinding = this$0.get_binding();
        SwipeRefreshLayout swipeRefreshLayout = fragmentSubjectRegistrationBinding != null ? fragmentSubjectRegistrationBinding.swipeLayout : null;
        if (swipeRefreshLayout == null) {
            return;
        }
        swipeRefreshLayout.setRefreshing(false);
    }

    private final void listenResponse() {
        getSubjectRegistrationViewModel().getResponse().observe(getViewLifecycleOwner(), new Observer() { // from class: in.etuwa.app.ui.subjectregistration.SubjectRegistrationFragment$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SubjectRegistrationFragment.listenResponse$lambda$3(this.f$0, (Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void listenResponse$lambda$3(SubjectRegistrationFragment this$0, Resource resource) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int i = WhenMappings.$EnumSwitchMapping$0[resource.getStatus().ordinal()];
        if (i == 1) {
            this$0.hideProgress();
            SubjectRegistrationResponse subjectRegistrationResponse = (SubjectRegistrationResponse) resource.getData();
            if (subjectRegistrationResponse != null) {
                this$0.getAdapter().addItems(subjectRegistrationResponse.getData());
                this$0.error = subjectRegistrationResponse.getError();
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
        FragmentSubjectRegistrationBinding fragmentSubjectRegistrationBinding = this$0.get_binding();
        if (fragmentSubjectRegistrationBinding == null || (recyclerView = fragmentSubjectRegistrationBinding.rvRegList) == null) {
            return;
        }
        String message = resource.getMessage();
        Intrinsics.checkNotNull(message);
        ToastExtKt.showErrorToast(recyclerView, message);
    }

    @Override // in.etuwa.app.ui.subjectregistration.SubjectRegistrationAdapter.RegListCallBack
    public void onViewClick(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "childFragmentManager");
        ViewSubjectRegistrationDialog viewSubjectRegistrationDialogNewInstance = ViewSubjectRegistrationDialog.INSTANCE.newInstance(id);
        viewSubjectRegistrationDialogNewInstance.setCallBack(this);
        viewSubjectRegistrationDialogNewInstance.show(childFragmentManager, (String) null);
    }

    @Override // in.etuwa.app.ui.subjectregistration.SubjectRegistrationAdapter.RegListCallBack
    public void onStatusClick(int position) {
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "childFragmentManager");
        SubjectRegStatusDialog subjectRegStatusDialogNewInstance = SubjectRegStatusDialog.INSTANCE.newInstance(position);
        subjectRegStatusDialogNewInstance.setCallBack(this);
        subjectRegStatusDialogNewInstance.show(childFragmentManager, (String) null);
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void showBaseView() {
        RecyclerView recyclerView;
        FragmentSubjectRegistrationBinding fragmentSubjectRegistrationBinding = get_binding();
        if (fragmentSubjectRegistrationBinding == null || (recyclerView = fragmentSubjectRegistrationBinding.rvRegList) == null) {
            return;
        }
        RecycleExtKt.show(recyclerView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (context instanceof MainCallBackListener) {
            this.listener = (MainCallBackListener) context;
            return;
        }
        throw new RuntimeException(context + " must implement OnFragmentInteractionListener");
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.listener = null;
        getAdapter().setRegListCallBack(null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this._binding = null;
    }

    @Override // in.etuwa.app.ui.subjectregistration.view.ViewSubjectRegistrationDialog.RegisterListener, in.etuwa.app.ui.subjectregistration.apply.ApplySubjectRegistrationDialog.RegisterListener
    public void dismiss() {
        getSubjectRegistrationViewModel().getData();
    }

    @Override // in.etuwa.app.ui.subjectregistration.applywithpreference.ApplyPreferenceSubRegDialog.AddPublicationListener
    public void onDismiss() {
        getSubjectRegistrationViewModel().getData();
    }
}