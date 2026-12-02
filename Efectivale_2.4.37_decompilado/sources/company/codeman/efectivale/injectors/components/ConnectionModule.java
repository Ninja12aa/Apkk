package company.codeman.efectivale.injectors.components;

import android.app.Application;
import android.content.Context;
import company.codeman.efectivale.connection.entities.AccessEntity;
import company.codeman.efectivale.connection.entities.AdministrationEntity;
import company.codeman.efectivale.connection.entities.CardManagementEntity;
import company.codeman.efectivale.connection.entities.ExpensesEntity;
import company.codeman.efectivale.connection.entities.LocationEntity;
import company.codeman.efectivale.connection.entities.MovementsEntity;
import company.codeman.efectivale.connection.entities.ReceiptsEntity;
import company.codeman.efectivale.connection.entities.net.NetAccessEntity;
import company.codeman.efectivale.connection.entities.net.NetAdministrationEntity;
import company.codeman.efectivale.connection.entities.net.NetCardManagementEntity;
import company.codeman.efectivale.connection.entities.net.NetExpensesEntity;
import company.codeman.efectivale.connection.entities.net.NetLocationEntity;
import company.codeman.efectivale.connection.entities.net.NetMovementsEntity;
import company.codeman.efectivale.connection.entities.net.NetReceiptsEntity;
import company.codeman.efectivale.connection.services.AccessService;
import company.codeman.efectivale.connection.services.AdministrationService;
import company.codeman.efectivale.connection.services.CardManagementService;
import company.codeman.efectivale.connection.services.ExpensesService;
import company.codeman.efectivale.connection.services.LocationService;
import company.codeman.efectivale.connection.services.MovementsService;
import company.codeman.efectivale.connection.services.ReceiptsService;
import dagger.Module;
import dagger.Provides;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.concurrent.TimeUnit;
import javax.inject.Singleton;
import okhttp3.Interceptor;
import okhttp3.a;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Module
/* loaded from: classes.dex */
public class ConnectionModule {
    /* JADX INFO: Access modifiers changed from: package-private */
    @Provides
    @Singleton
    public a6.b provideOkHttpCache(Application application) {
        File file = new File(application.getCacheDir(), "efectivale-http-cache");
        if (!file.exists()) {
            file.mkdirs();
        }
        return new a6.b(file, 10485760L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Provides
    @Singleton
    public okhttp3.a provideOkHttpClient(a6.b bVar, Interceptor interceptor) {
        a.C0161a c7 = new a.C0161a().c(bVar);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        return c7.d(90L, timeUnit).N(90L, timeUnit).a(interceptor).b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Provides
    @Singleton
    public AccessEntity providesAccessEntity(Retrofit retrofit) {
        return new NetAccessEntity((AccessService) retrofit.create(AccessService.class));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Provides
    @Singleton
    public AdministrationEntity providesAdministrationEntity(Retrofit retrofit) {
        return new NetAdministrationEntity((AdministrationService) retrofit.create(AdministrationService.class));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Provides
    @Singleton
    public CardManagementEntity providesCardManagementEntity(Retrofit retrofit) {
        return new NetCardManagementEntity((CardManagementService) retrofit.create(CardManagementService.class));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Provides
    @Singleton
    public u4.a providesDataConfiguration() {
        return new u4.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Provides
    @Singleton
    public ExpensesEntity providesExpensesEntity(Retrofit retrofit) {
        return new NetExpensesEntity((ExpensesService) retrofit.create(ExpensesService.class));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Provides
    @Singleton
    public Interceptor providesInterceptor(Context context) {
        return new u4.b(context);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Provides
    @Singleton
    public LocationEntity providesLocationEntity(Retrofit retrofit) {
        return new NetLocationEntity((LocationService) retrofit.create(LocationService.class));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Provides
    @Singleton
    public MovementsEntity providesMovementsEntity(Retrofit retrofit) {
        return new NetMovementsEntity((MovementsService) retrofit.create(MovementsService.class));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Provides
    @Singleton
    public ReceiptsEntity providesReceiptsEntity(Retrofit retrofit) {
        return new NetReceiptsEntity((ReceiptsService) retrofit.create(ReceiptsService.class));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Provides
    @Singleton
    public Retrofit providesRetrofit(okhttp3.a aVar, u4.a aVar2) {
        return new Retrofit.Builder().baseUrl("https://ws2.efectivale.com.mx:44343/Efectivale-WS-AppPro/rest/").client(aVar).addConverterFactory(GsonConverterFactory.create(new j4.c())).addCallAdapterFactory(RxJava2CallAdapterFactory.createWithScheduler(Schedulers.io())).build();
    }
}
