package in.etuwa.app.ui.university;

import android.content.BroadcastReceiver;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.itextpdf.styledxmlparser.css.CommonCssConstants;
import com.itextpdf.svg.SvgConstants;
import in.etuwa.app.R;
import in.etuwa.app.data.model.DownloadModel;
import in.etuwa.app.data.model.university.UniversityResultResponse;
import in.etuwa.app.data.preference.SharedPrefManager;
import in.etuwa.app.databinding.UniversityResultFragmentBinding;
import in.etuwa.app.helper.DownloadManagerHelper;
import in.etuwa.app.helper.ValidChecker;
import in.etuwa.app.ui.base.BaseFragment;
import in.etuwa.app.utils.AppConstant;
import in.etuwa.app.utils.Resource;
import in.etuwa.app.utils.Status;
import in.etuwa.app.utils.ToastExtKt;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.androidx.viewmodel.ext.android.GetViewModelFactoryKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: UniversityResultFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class UniversityResultFragment extends BaseFragment implements UniversityResultAdapter.CallBack {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private UniversityResultFragmentBinding _binding;

    /* JADX INFO: renamed from: adapter$delegate, reason: from kotlin metadata */
    private final Lazy adapter;
    private ArrayList<DownloadModel> downList;
    private String id;
    private boolean isWithHeld;
    private final BroadcastReceiver onDownloadComplete;

    /* JADX INFO: renamed from: preference$delegate, reason: from kotlin metadata */
    private final Lazy preference;

    /* JADX INFO: renamed from: universityResultViewModel$delegate, reason: from kotlin metadata */
    private final Lazy universityResultViewModel;

    /* JADX INFO: compiled from: UniversityResultFragment.kt */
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
    public static final UniversityResultFragment newInstance(String str) {
        return INSTANCE.newInstance(str);
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void hideBaseView() {
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void hideProgress() {
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void showBaseView() {
    }

    @Override // in.etuwa.app.ui.base.BaseFragment
    protected void showProgress() {
    }

    public UniversityResultFragment() {
        final UniversityResultFragment universityResultFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: in.etuwa.app.ui.university.UniversityResultFragment$special$$inlined$viewModel$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return universityResultFragment;
            }
        };
        final Scope koinScope = AndroidKoinScopeExtKt.getKoinScope(universityResultFragment);
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.universityResultViewModel = FragmentViewModelLazyKt.createViewModelLazy(universityResultFragment, Reflection.getOrCreateKotlinClass(UniversityResultViewModel.class), new Function0<ViewModelStore>() { // from class: in.etuwa.app.ui.university.UniversityResultFragment$special$$inlined$viewModel$default$3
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
        }, new Function0<ViewModelProvider.Factory>() { // from class: in.etuwa.app.ui.university.UniversityResultFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return GetViewModelFactoryKt.getViewModelFactory((ViewModelStoreOwner) function0.invoke(), Reflection.getOrCreateKotlinClass(UniversityResultViewModel.class), qualifier, b, null, koinScope);
            }
        });
        final UniversityResultFragment universityResultFragment2 = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b2 = 0 == true ? 1 : 0;
        final byte b3 = 0 == true ? 1 : 0;
        this.adapter = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<UniversityResultAdapter>() { // from class: in.etuwa.app.ui.university.UniversityResultFragment$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.ui.university.UniversityResultAdapter, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final UniversityResultAdapter invoke() {
                ComponentCallbacks componentCallbacks = universityResultFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(UniversityResultAdapter.class), b2, b3);
            }
        });
        this.downList = new ArrayList<>();
        LazyThreadSafetyMode lazyThreadSafetyMode2 = LazyThreadSafetyMode.SYNCHRONIZED;
        final byte b4 = 0 == true ? 1 : 0;
        final byte b5 = 0 == true ? 1 : 0;
        this.preference = LazyKt.lazy(lazyThreadSafetyMode2, (Function0) new Function0<SharedPrefManager>() { // from class: in.etuwa.app.ui.university.UniversityResultFragment$special$$inlined$inject$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [in.etuwa.app.data.preference.SharedPrefManager, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final SharedPrefManager invoke() {
                ComponentCallbacks componentCallbacks = universityResultFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(SharedPrefManager.class), b4, b5);
            }
        });
        this.onDownloadComplete = new BroadcastReceiver() { // from class: in.etuwa.app.ui.university.UniversityResultFragment$onDownloadComplete$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(intent, "intent");
                long longExtra = intent.getLongExtra("extra_download_id", -1L);
                try {
                    ArrayList arrayList = this.this$0.downList;
                    UniversityResultFragment universityResultFragment3 = this.this$0;
                    int i = 0;
                    for (Object obj : arrayList) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        DownloadModel downloadModel = (DownloadModel) obj;
                        if (downloadModel.getId() == longExtra) {
                            universityResultFragment3.getAdapter().notifyDataChanged(((DownloadModel) universityResultFragment3.downList.get(i)).getPosition());
                            universityResultFragment3.downList.remove(new DownloadModel(downloadModel.getId(), i));
                        }
                        i = i2;
                    }
                } catch (Exception unused) {
                }
            }
        };
    }

    private final UniversityResultViewModel getUniversityResultViewModel() {
        return (UniversityResultViewModel) this.universityResultViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UniversityResultAdapter getAdapter() {
        return (UniversityResultAdapter) this.adapter.getValue();
    }

    /* JADX INFO: renamed from: getBinding, reason: from getter */
    private final UniversityResultFragmentBinding get_binding() {
        return this._binding;
    }

    public final String getId() {
        return this.id;
    }

    public final void setId(String str) {
        this.id = str;
    }

    private final SharedPrefManager getPreference() {
        return (SharedPrefManager) this.preference.getValue();
    }

    /* JADX INFO: compiled from: UniversityResultFragment.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lin/etuwa/app/ui/university/UniversityResultFragment$Companion;", "", "()V", "newInstance", "Lin/etuwa/app/ui/university/UniversityResultFragment;", "id", "", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final UniversityResultFragment newInstance(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            UniversityResultFragment universityResultFragment = new UniversityResultFragment();
            Bundle bundle = new Bundle();
            bundle.putString("id", id);
            universityResultFragment.setArguments(bundle);
            return universityResultFragment;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.id = arguments.getString("id");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = UniversityResultFragmentBinding.inflate(inflater, container, false);
        UniversityResultFragmentBinding universityResultFragmentBinding = get_binding();
        if (universityResultFragmentBinding != null) {
            universityResultFragmentBinding.setUniversityResultViewModel(getUniversityResultViewModel());
        }
        UniversityResultFragmentBinding universityResultFragmentBinding2 = get_binding();
        if (universityResultFragmentBinding2 != null) {
            universityResultFragmentBinding2.setLifecycleOwner(getViewLifecycleOwner());
        }
        UniversityResultFragmentBinding universityResultFragmentBinding3 = get_binding();
        if (universityResultFragmentBinding3 != null) {
            return universityResultFragmentBinding3.getRoot();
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
            activity.setTitle("University Result");
        }
        listenResponse();
        getPreference().setNewLogin(false);
        UniversityResultViewModel universityResultViewModel = getUniversityResultViewModel();
        String str = this.id;
        Intrinsics.checkNotNull(str);
        universityResultViewModel.getUniversityResultResponse(str);
        UniversityResultFragmentBinding universityResultFragmentBinding = get_binding();
        RecyclerView recyclerView = universityResultFragmentBinding != null ? universityResultFragmentBinding.rvResultList : null;
        if (recyclerView != null) {
            recyclerView.setAdapter(getAdapter());
        }
        getAdapter().setCallBack(this);
    }

    private final void listenResponse() {
        getUniversityResultViewModel().getResponse().observe(getViewLifecycleOwner(), new Observer() { // from class: in.etuwa.app.ui.university.UniversityResultFragment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                UniversityResultFragment.listenResponse$lambda$2(this.f$0, (Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void listenResponse$lambda$2(UniversityResultFragment this$0, Resource resource) {
        RecyclerView rvResultList;
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int i = WhenMappings.$EnumSwitchMapping$0[resource.getStatus().ordinal()];
        if (i != 1) {
            if (i == 2) {
                this$0.showProgress();
                return;
            }
            if (i == 3) {
                this$0.hideProgress();
                return;
            }
            if (i != 4) {
                return;
            }
            this$0.hideProgress();
            UniversityResultFragmentBinding universityResultFragmentBinding = this$0.get_binding();
            if (universityResultFragmentBinding == null || (recyclerView = universityResultFragmentBinding.rvResultList) == null) {
                return;
            }
            String message = resource.getMessage();
            Intrinsics.checkNotNull(message);
            ToastExtKt.showErrorToast(recyclerView, message);
            return;
        }
        this$0.hideProgress();
        UniversityResultResponse universityResultResponse = (UniversityResultResponse) resource.getData();
        if (universityResultResponse == null) {
            return;
        }
        if (Intrinsics.areEqual(universityResultResponse.getError(), "")) {
            UniversityResultFragmentBinding universityResultFragmentBinding2 = this$0.get_binding();
            TextView textView = universityResultFragmentBinding2 != null ? universityResultFragmentBinding2.tvEarnedCredit : null;
            if (textView != null) {
                textView.setText(universityResultResponse.getEarned_credit());
            }
            UniversityResultFragmentBinding universityResultFragmentBinding3 = this$0.get_binding();
            TextView textView2 = universityResultFragmentBinding3 != null ? universityResultFragmentBinding3.tvSgpa : null;
            if (textView2 != null) {
                textView2.setText(universityResultResponse.getSgpa());
            }
            UniversityResultFragmentBinding universityResultFragmentBinding4 = this$0.get_binding();
            TextView textView3 = universityResultFragmentBinding4 != null ? universityResultFragmentBinding4.regNo : null;
            if (textView3 != null) {
                textView3.setText(universityResultResponse.getReg_no());
            }
            UniversityResultFragmentBinding universityResultFragmentBinding5 = this$0.get_binding();
            TextView textView4 = universityResultFragmentBinding5 != null ? universityResultFragmentBinding5.progName : null;
            if (textView4 != null) {
                textView4.setText(universityResultResponse.getProgram());
            }
            UniversityResultFragmentBinding universityResultFragmentBinding6 = this$0.get_binding();
            TextView textView5 = universityResultFragmentBinding6 != null ? universityResultFragmentBinding6.branchName : null;
            if (textView5 != null) {
                textView5.setText(universityResultResponse.getBranch());
            }
            UniversityResultFragmentBinding universityResultFragmentBinding7 = this$0.get_binding();
            TextView textView6 = universityResultFragmentBinding7 != null ? universityResultFragmentBinding7.semName : null;
            if (textView6 != null) {
                textView6.setText(universityResultResponse.getSemester());
            }
            if (universityResultResponse.getResult().size() > 0) {
                this$0.getAdapter().addItems(universityResultResponse.getResult());
                int size = universityResultResponse.getResult().size() - 1;
                if (size < 0) {
                    return;
                }
                int i2 = 0;
                while (true) {
                    if (universityResultResponse.getResult().get(i2).getWithheld()) {
                        UniversityResultFragmentBinding universityResultFragmentBinding8 = this$0.get_binding();
                        TextView textView7 = universityResultFragmentBinding8 != null ? universityResultFragmentBinding8.tvSgpa : null;
                        if (textView7 != null) {
                            textView7.setText("Withheld");
                        }
                        UniversityResultFragmentBinding universityResultFragmentBinding9 = this$0.get_binding();
                        TextView textView8 = universityResultFragmentBinding9 != null ? universityResultFragmentBinding9.tvEarnedCredit : null;
                        if (textView8 != null) {
                            textView8.setText("Withheld");
                        }
                    }
                    if (i2 == size) {
                        return;
                    } else {
                        i2++;
                    }
                }
            } else {
                this$0.getAdapter().clear();
            }
        } else {
            UniversityResultFragmentBinding universityResultFragmentBinding10 = this$0.get_binding();
            if (universityResultFragmentBinding10 != null && (rvResultList = universityResultFragmentBinding10.rvResultList) != null) {
                Intrinsics.checkNotNullExpressionValue(rvResultList, "rvResultList");
                ToastExtKt.showInfoToast(rvResultList, universityResultResponse.getError());
            }
            this$0.getAdapter().clear();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this._binding = null;
    }

    private final void downloadClicked(String url, int position, boolean flag) {
        RecyclerView recyclerView;
        String strReplace = new Regex("[^A-Za-z0-9.]").replace(StringsKt.substringAfterLast$default(url, RemoteSettings.FORWARD_SLASH_STRING, (String) null, 2, (Object) null), "");
        String str = flag ? AppConstant.INTERNSHIP_PATH : AppConstant.UPLOAD_INTERNSHIP_PATH;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext()");
        if (new ValidChecker(contextRequireContext).checkPermission() || Build.VERSION.SDK_INT >= 33) {
            if (checkFileExistence(strReplace, flag)) {
                Context contextRequireContext2 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext()");
                new DownloadManagerHelper(contextRequireContext2).openFile(strReplace, str);
                return;
            }
            try {
                UniversityResultFragmentBinding universityResultFragmentBinding = get_binding();
                if (universityResultFragmentBinding != null && (recyclerView = universityResultFragmentBinding.rvResultList) != null) {
                    String string = getString(R.string.download_started);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.download_started)");
                    ToastExtKt.showInfoToast(recyclerView, string);
                }
                Context contextRequireContext3 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext()");
                long jStartDownloading = new DownloadManagerHelper(contextRequireContext3).startDownloading(str, url);
                Context context = getContext();
                if (context != null) {
                    context.registerReceiver(this.onDownloadComplete, new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE"));
                }
                this.downList.add(new DownloadModel(jStartDownloading, position));
                return;
            } catch (Exception unused) {
                return;
            }
        }
        requestPermission();
    }

    @Override // in.etuwa.app.ui.university.UniversityResultAdapter.CallBack
    public boolean checkFileExistence(String fileName, boolean flag) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        if (flag) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext()");
            return new ValidChecker(contextRequireContext).checkFileExistence(fileName, AppConstant.INTERNSHIP_PATH);
        }
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext()");
        return new ValidChecker(contextRequireContext2).checkFileExistence(fileName, AppConstant.UPLOAD_INTERNSHIP_PATH);
    }

    private final void requestPermission() {
        try {
            if (ActivityCompat.shouldShowRequestPermissionRationale(requireActivity(), "android.permission.WRITE_EXTERNAL_STORAGE") && ActivityCompat.shouldShowRequestPermissionRationale(requireActivity(), "android.permission.READ_EXTERNAL_STORAGE")) {
                new AlertDialog.Builder(requireContext()).setTitle(getString(R.string.storage_permission_title)).setMessage(getString(R.string.storage_permission)).setPositiveButton("OK", new DialogInterface.OnClickListener() { // from class: in.etuwa.app.ui.university.UniversityResultFragment$$ExternalSyntheticLambda1
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        UniversityResultFragment.requestPermission$lambda$3(this.f$0, dialogInterface, i);
                    }
                }).create().show();
            } else {
                ActivityCompat.requestPermissions(requireActivity(), new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"}, 1);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestPermission$lambda$3(UniversityResultFragment this$0, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ActivityCompat.requestPermissions(this$0.requireActivity(), new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"}, 1);
    }
}