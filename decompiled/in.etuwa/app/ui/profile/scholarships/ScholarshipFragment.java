package in.etuwa.app.ui.profile.scholarships;

import android.content.ComponentCallbacks;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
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
import com.itextpdf.styledxmlparser.css.CommonCssConstants;
import com.itextpdf.svg.SvgConstants;
import in.etuwa.app.data.model.SuccessResponse;
import in.etuwa.app.data.model.profileasiet.scholarships.ScholarshipsResponse;
import in.etuwa.app.data.preference.SharedPrefManager;
import in.etuwa.app.databinding.FragmentScholarshipBinding;
import in.etuwa.app.ui.base.BaseFragment;
import in.etuwa.app.ui.profile.scholarships.add.AddScholarshipDialog;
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
import org.bouncycastle.i18n.ErrorBundle;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.androidx.viewmodel.ext.android.GetViewModelFactoryKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: ScholarshipFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ScholarshipFragment extends BaseFragment implements ScholarshipAdapter.ScholarshipListener, AddScholarshipDialog.AddScholarshipListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private FragmentScholarshipBinding _binding;

    /* JADX INFO: renamed from: adapter$delegate, reason: from kotlin metadata */
    private final Lazy adapter;

    /* JADX INFO: renamed from: preference$delegate, reason: from kotlin metadata */
    private final Lazy preference;

    /* JADX INFO: renamed from: scholarshipViewModel$delegate, reason: from kotlin metadata */
    private final Lazy scholarshipViewModel;

    /* JADX INFO: compiled from: ScholarshipFragment.kt */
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final void deleteView$lambda$7(DialogInterface dialogInterface, int i) {
    }

    @JvmStatic
    public static final ScholarshipFragment newInstance() {
        return INSTANCE.newInstance();
    }

    @Override // in.etuwa.app.ui.profile.scholarships.ScholarshipAdapter.ScholarshipListener
    public boolean checkFileExistence(String fileName) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        return true;
    }

    @Override // in.etuwa.app.ui.profile.scholarships.ScholarshipAdapter.ScholarshipListener
    public void downloadFile(String url, int position) {
        Intrinsics.checkNotNullParameter(url, "url");
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void hideProgress() {
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void showProgress() {
    }

    public ScholarshipFragment() {
        final ScholarshipFragment scholarshipFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: in.etuwa.app.ui.profile.scholarships.ScholarshipFragment$special$$inlined$viewModel$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return scholarshipFragment;
            }
        };
        final Scope koinScope = AndroidKoinScopeExtKt.getKoinScope(scholarshipFragment);
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.scholarshipViewModel = FragmentViewModelLazyKt.createViewModelLazy(scholarshipFragment, Reflection.getOrCreateKotlinClass(ScholarshipViewModel.class), new Function0<ViewModelStore>() { // from class: in.etuwa.app.ui.profile.scholarships.ScholarshipFragment$special$$inlined$viewModel$default$3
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
        }, new Function0<ViewModelProvider.Factory>() { // from class: in.etuwa.app.ui.profile.scholarships.ScholarshipFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return GetViewModelFactoryKt.getViewModelFactory((ViewModelStoreOwner) function0.invoke(), Reflection.getOrCreateKotlinClass(ScholarshipViewModel.class), qualifier, b, null, koinScope);
            }
        });
        final ScholarshipFragment scholarshipFragment2 = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b2 = 0 == true ? 1 : 0;
        final byte b3 = 0 == true ? 1 : 0;
        this.adapter = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<ScholarshipAdapter>() { // from class: in.etuwa.app.ui.profile.scholarships.ScholarshipFragment$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.ui.profile.scholarships.ScholarshipAdapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final ScholarshipAdapter invoke() {
                ComponentCallbacks componentCallbacks = scholarshipFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(ScholarshipAdapter.class), b2, b3);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyMode2 = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b4 = 0 == true ? 1 : 0;
        final byte b5 = 0 == true ? 1 : 0;
        this.preference = LazyKt.lazy(lazyThreadSafetyMode2, (Function0) new Function0<SharedPrefManager>() { // from class: in.etuwa.app.ui.profile.scholarships.ScholarshipFragment$special$$inlined$inject$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.data.preference.SharedPrefManager, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final SharedPrefManager invoke() {
                ComponentCallbacks componentCallbacks = scholarshipFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(SharedPrefManager.class), b4, b5);
            }
        });
    }

    private final ScholarshipViewModel getScholarshipViewModel() {
        return (ScholarshipViewModel) this.scholarshipViewModel.getValue();
    }

    private final ScholarshipAdapter getAdapter() {
        return (ScholarshipAdapter) this.adapter.getValue();
    }

    /* JADX INFO: renamed from: getBinding, reason: from getter */
    private final FragmentScholarshipBinding get_binding() {
        return this._binding;
    }

    private final SharedPrefManager getPreference() {
        return (SharedPrefManager) this.preference.getValue();
    }

    /* JADX INFO: compiled from: ScholarshipFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lin/etuwa/app/ui/profile/scholarships/ScholarshipFragment$Companion;", "", "()V", "newInstance", "Lin/etuwa/app/ui/profile/scholarships/ScholarshipFragment;", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final ScholarshipFragment newInstance() {
            return new ScholarshipFragment();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = FragmentScholarshipBinding.inflate(inflater, container, false);
        FragmentScholarshipBinding fragmentScholarshipBinding = get_binding();
        if (fragmentScholarshipBinding != null) {
            fragmentScholarshipBinding.setScholarshipViewModel(getScholarshipViewModel());
        }
        FragmentScholarshipBinding fragmentScholarshipBinding2 = get_binding();
        if (fragmentScholarshipBinding2 != null) {
            fragmentScholarshipBinding2.setLifecycleOwner(getViewLifecycleOwner());
        }
        FragmentScholarshipBinding fragmentScholarshipBinding3 = get_binding();
        if (fragmentScholarshipBinding3 != null) {
            return fragmentScholarshipBinding3.getRoot();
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
        TextView textView;
        SwipeRefreshLayout swipeRefreshLayout;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setTitle("Scholarships");
        }
        hideBaseView();
        FragmentScholarshipBinding fragmentScholarshipBinding = get_binding();
        RecyclerView recyclerView = fragmentScholarshipBinding != null ? fragmentScholarshipBinding.rvScholarship : null;
        if (recyclerView != null) {
            recyclerView.setAdapter(getAdapter());
        }
        getAdapter().setScholarshipListener(this);
        getPreference().setNewLogin(false);
        listenResponse();
        listenDeleteResponse();
        getScholarshipViewModel().getScholarshipData();
        FragmentScholarshipBinding fragmentScholarshipBinding2 = get_binding();
        if (fragmentScholarshipBinding2 != null && (swipeRefreshLayout = fragmentScholarshipBinding2.swipeLayout) != null) {
            swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: in.etuwa.app.ui.profile.scholarships.ScholarshipFragment$$ExternalSyntheticLambda3
                @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
                public final void onRefresh() {
                    ScholarshipFragment.setUp$lambda$0(this.f$0);
                }
            });
        }
        FragmentScholarshipBinding fragmentScholarshipBinding3 = get_binding();
        if (fragmentScholarshipBinding3 == null || (textView = fragmentScholarshipBinding3.addBtn) == null) {
            return;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.profile.scholarships.ScholarshipFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ScholarshipFragment.setUp$lambda$1(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUp$lambda$0(ScholarshipFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getScholarshipViewModel().getScholarshipData();
        FragmentScholarshipBinding fragmentScholarshipBinding = this$0.get_binding();
        SwipeRefreshLayout swipeRefreshLayout = fragmentScholarshipBinding != null ? fragmentScholarshipBinding.swipeLayout : null;
        if (swipeRefreshLayout == null) {
            return;
        }
        swipeRefreshLayout.setRefreshing(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUp$lambda$1(ScholarshipFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        FragmentManager childFragmentManager = this$0.getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "childFragmentManager");
        AddScholarshipDialog addScholarshipDialogNewInstance = AddScholarshipDialog.INSTANCE.newInstance("", "");
        addScholarshipDialogNewInstance.setCallBack(this$0);
        addScholarshipDialogNewInstance.show(childFragmentManager, (String) null);
    }

    private final void listenResponse() {
        getScholarshipViewModel().getResponse().observe(getViewLifecycleOwner(), new Observer() { // from class: in.etuwa.app.ui.profile.scholarships.ScholarshipFragment$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ScholarshipFragment.listenResponse$lambda$3(this.f$0, (Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void listenResponse$lambda$3(ScholarshipFragment this$0, Resource resource) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int i = WhenMappings.$EnumSwitchMapping$0[resource.getStatus().ordinal()];
        if (i == 1) {
            this$0.hideProgress();
            ScholarshipsResponse scholarshipsResponse = (ScholarshipsResponse) resource.getData();
            if (scholarshipsResponse != null) {
                this$0.showBaseView();
                this$0.getAdapter().addItems(scholarshipsResponse.getScholarship());
                return;
            }
            return;
        }
        if (i == 2) {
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
        FragmentScholarshipBinding fragmentScholarshipBinding = this$0.get_binding();
        if (fragmentScholarshipBinding == null || (recyclerView = fragmentScholarshipBinding.rvScholarship) == null) {
            return;
        }
        String message = resource.getMessage();
        Intrinsics.checkNotNull(message);
        ToastExtKt.showErrorToast(recyclerView, message);
    }

    private final void listenDeleteResponse() {
        getScholarshipViewModel().getDeleteResponse().observe(getViewLifecycleOwner(), new Observer() { // from class: in.etuwa.app.ui.profile.scholarships.ScholarshipFragment$$ExternalSyntheticLambda5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ScholarshipFragment.listenDeleteResponse$lambda$5(this.f$0, (Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void listenDeleteResponse$lambda$5(ScholarshipFragment this$0, Resource resource) {
        RecyclerView rvScholarship;
        RecyclerView rvScholarship2;
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int i = WhenMappings.$EnumSwitchMapping$0[resource.getStatus().ordinal()];
        if (i != 1) {
            if (i == 3) {
                this$0.hideProgress();
                return;
            }
            if (i != 4) {
                return;
            }
            this$0.hideProgress();
            FragmentScholarshipBinding fragmentScholarshipBinding = this$0.get_binding();
            if (fragmentScholarshipBinding == null || (recyclerView = fragmentScholarshipBinding.rvScholarship) == null) {
                return;
            }
            String message = resource.getMessage();
            Intrinsics.checkNotNull(message);
            ToastExtKt.showErrorToast(recyclerView, message);
            return;
        }
        this$0.hideProgress();
        SuccessResponse successResponse = (SuccessResponse) resource.getData();
        if (successResponse != null) {
            if (successResponse.getSuccess()) {
                FragmentScholarshipBinding fragmentScholarshipBinding2 = this$0.get_binding();
                if (fragmentScholarshipBinding2 != null && (rvScholarship2 = fragmentScholarshipBinding2.rvScholarship) != null) {
                    Intrinsics.checkNotNullExpressionValue(rvScholarship2, "rvScholarship");
                    ToastExtKt.showSuccessToast(rvScholarship2, successResponse.getMessage());
                }
                this$0.getScholarshipViewModel().getScholarshipData();
                return;
            }
            FragmentScholarshipBinding fragmentScholarshipBinding3 = this$0.get_binding();
            if (fragmentScholarshipBinding3 == null || (rvScholarship = fragmentScholarshipBinding3.rvScholarship) == null) {
                return;
            }
            Intrinsics.checkNotNullExpressionValue(rvScholarship, "rvScholarship");
            ToastExtKt.showErrorToast(rvScholarship, successResponse.getMessage());
        }
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void showBaseView() {
        RecyclerView recyclerView;
        FragmentScholarshipBinding fragmentScholarshipBinding = get_binding();
        if (fragmentScholarshipBinding == null || (recyclerView = fragmentScholarshipBinding.rvScholarship) == null) {
            return;
        }
        RecycleExtKt.show(recyclerView);
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void hideBaseView() {
        RecyclerView recyclerView;
        FragmentScholarshipBinding fragmentScholarshipBinding = get_binding();
        if (fragmentScholarshipBinding == null || (recyclerView = fragmentScholarshipBinding.rvScholarship) == null) {
            return;
        }
        RecycleExtKt.hide(recyclerView);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this._binding = null;
    }

    @Override // in.etuwa.app.ui.profile.scholarships.ScholarshipAdapter.ScholarshipListener
    public void editBtnClicked(String id, String details) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(details, "details");
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "childFragmentManager");
        AddScholarshipDialog addScholarshipDialogNewInstance = AddScholarshipDialog.INSTANCE.newInstance(id, details);
        addScholarshipDialogNewInstance.setCallBack(this);
        addScholarshipDialogNewInstance.show(childFragmentManager, (String) null);
    }

    private final void deleteView(final String id) {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        builder.setMessage("Are you sure you want to Delete?");
        builder.setPositiveButton("Delete", new DialogInterface.OnClickListener() { // from class: in.etuwa.app.ui.profile.scholarships.ScholarshipFragment$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ScholarshipFragment.deleteView$lambda$6(this.f$0, id, dialogInterface, i);
            }
        });
        builder.setNegativeButton("cancel", new DialogInterface.OnClickListener() { // from class: in.etuwa.app.ui.profile.scholarships.ScholarshipFragment$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ScholarshipFragment.deleteView$lambda$7(dialogInterface, i);
            }
        });
        builder.setCancelable(false);
        builder.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void deleteView$lambda$6(ScholarshipFragment this$0, String id, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(id, "$id");
        this$0.getScholarshipViewModel().deleteScholarshipData(id);
    }

    @Override // in.etuwa.app.ui.profile.scholarships.ScholarshipAdapter.ScholarshipListener
    public void deleteBtnClicked(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        deleteView(id);
    }

    @Override // in.etuwa.app.ui.profile.scholarships.add.AddScholarshipDialog.AddScholarshipListener
    public void onDismiss() {
        getScholarshipViewModel().getScholarshipData();
    }
}