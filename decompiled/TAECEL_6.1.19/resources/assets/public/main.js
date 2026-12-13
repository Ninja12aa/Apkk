(self["webpackChunkapp"] = self["webpackChunkapp"] || []).push([["main"],{

/***/ 94114:
/*!***************************************!*\
  !*** ./src/app/app-routing.module.ts ***!
  \***************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

"use strict";
__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   AppRoutingModule: () => (/* binding */ AppRoutingModule)
/* harmony export */ });
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! @angular/core */ 37580);
var _AppRoutingModule;



const routes = [{
  path: '',
  redirectTo: '',
  pathMatch: 'full'
}, {
  path: 'home',
  loadChildren: () => Promise.all(/*! import() */[__webpack_require__.e("default-src_app_services_chatwoot_chatwoot_service_ts-src_app_shared_shared_module_ts"), __webpack_require__.e("src_app_pages_home_home_module_ts")]).then(__webpack_require__.bind(__webpack_require__, /*! ./pages/home/home.module */ 96998)).then(m => m.HomePageModule)
}, {
  path: 'login',
  loadChildren: () => Promise.all(/*! import() */[__webpack_require__.e("default-src_app_services_chatwoot_chatwoot_service_ts-src_app_shared_shared_module_ts"), __webpack_require__.e("common"), __webpack_require__.e("src_app_pages_user_login_login_module_ts")]).then(__webpack_require__.bind(__webpack_require__, /*! ./pages/user/login/login.module */ 57118)).then(m => m.LoginPageModule)
}, {
  path: 'slides',
  loadChildren: () => __webpack_require__.e(/*! import() */ "src_app_pages_slides_slides_module_ts").then(__webpack_require__.bind(__webpack_require__, /*! ./pages/slides/slides.module */ 98540)).then(m => m.SlidesPageModule)
}, {
  path: 'schedule',
  loadChildren: () => Promise.all(/*! import() */[__webpack_require__.e("default-src_app_components_components_module_ts"), __webpack_require__.e("default-src_app_pages_user_users_schedule_schedule_module_ts"), __webpack_require__.e("src_app_shared_shared_module_ts-_1ac10")]).then(__webpack_require__.bind(__webpack_require__, /*! ./pages/user/users/schedule/schedule.module */ 75915)).then(m => m.SchedulePageModule)
}, {
  path: 'nip',
  loadChildren: () => __webpack_require__.e(/*! import() */ "src_app_pages_user_nip_nip_module_ts").then(__webpack_require__.bind(__webpack_require__, /*! ./pages/user/nip/nip.module */ 76146)).then(m => m.NipPageModule)
}, {
  path: 'signup',
  loadChildren: () => Promise.all(/*! import() */[__webpack_require__.e("default-src_app_services_chatwoot_chatwoot_service_ts-src_app_shared_shared_module_ts"), __webpack_require__.e("common"), __webpack_require__.e("src_app_pages_user_signup_signup_module_ts")]).then(__webpack_require__.bind(__webpack_require__, /*! ./pages/user/signup/signup.module */ 27996)).then(m => m.SignupPageModule)
}, {
  path: 'nip2',
  loadChildren: () => __webpack_require__.e(/*! import() */ "src_app_pages_user_nip2_nip2_module_ts").then(__webpack_require__.bind(__webpack_require__, /*! ./pages/user/nip2/nip2.module */ 25210)).then(m => m.Nip2PageModule)
}, {
  path: 'advice-nip',
  loadChildren: () => __webpack_require__.e(/*! import() */ "src_app_pages_user_advice-nip_advice-nip_module_ts").then(__webpack_require__.bind(__webpack_require__, /*! ./pages/user/advice-nip/advice-nip.module */ 40120)).then(m => m.AdviceNipPageModule)
}, {
  path: 'inicio',
  loadChildren: () => Promise.all(/*! import() */[__webpack_require__.e("default-src_app_components_components_module_ts"), __webpack_require__.e("default-src_app_services_chatwoot_chatwoot_service_ts-src_app_shared_shared_module_ts"), __webpack_require__.e("common"), __webpack_require__.e("src_app_pages_inicio_inicio_module_ts")]).then(__webpack_require__.bind(__webpack_require__, /*! ./pages/inicio/inicio.module */ 45678)).then(m => m.InicioPageModule)
}, {
  path: 'ventas',
  loadChildren: () => Promise.all(/*! import() */[__webpack_require__.e("default-src_app_components_components_module_ts"), __webpack_require__.e("common"), __webpack_require__.e("src_app_pages_sales_ventas_ventas_module_ts")]).then(__webpack_require__.bind(__webpack_require__, /*! ./pages/sales/ventas/ventas.module */ 28343)).then(m => m.VentasPageModule)
}, {
  path: 'bag-sales-report',
  loadChildren: () => Promise.all(/*! import() */[__webpack_require__.e("default-src_app_components_components_module_ts"), __webpack_require__.e("common"), __webpack_require__.e("src_app_pages_buy-report_bag-sales-report_bag-sales-report_module_ts")]).then(__webpack_require__.bind(__webpack_require__, /*! ./pages/buy-report/bag-sales-report/bag-sales-report.module */ 6)).then(m => m.BagSalesReportPageModule)
}, {
  path: 'consulta-ventas',
  loadChildren: () => Promise.all(/*! import() */[__webpack_require__.e("default-src_app_components_components_module_ts"), __webpack_require__.e("default-node_modules_date-fns_esm_format_index_js-node_modules_date-fns_esm_parseISO_index_js"), __webpack_require__.e("src_app_pages_reports_consulta-ventas_consulta-ventas_module_ts")]).then(__webpack_require__.bind(__webpack_require__, /*! ./pages/reports/consulta-ventas/consulta-ventas.module */ 35942)).then(m => m.ConsultaVentasPageModule)
}, {
  path: 'consult-reports',
  loadChildren: () => Promise.all(/*! import() */[__webpack_require__.e("default-src_app_components_components_module_ts"), __webpack_require__.e("default-node_modules_date-fns_esm_format_index_js-node_modules_date-fns_esm_parseISO_index_js"), __webpack_require__.e("src_app_pages_reports_consult-reports_consult-reports_module_ts")]).then(__webpack_require__.bind(__webpack_require__, /*! ./pages/reports/consult-reports/consult-reports.module */ 20906)).then(m => m.ConsultReportsPageModule)
}, {
  path: 'bag-list',
  loadChildren: () => Promise.all(/*! import() */[__webpack_require__.e("default-src_app_components_components_module_ts"), __webpack_require__.e("default-src_app_services_descargas_descargas_service_ts-src_app_shared_shared_module_ts-node_-dbef92"), __webpack_require__.e("common"), __webpack_require__.e("src_app_pages_bank-account_bag-list_bag-list_module_ts")]).then(__webpack_require__.bind(__webpack_require__, /*! ./pages/bank-account/bag-list/bag-list.module */ 4607)).then(m => m.BagListPageModule)
}, {
  path: 'notification-list',
  loadChildren: () => Promise.all(/*! import() */[__webpack_require__.e("default-src_app_components_components_module_ts"), __webpack_require__.e("src_app_pages_notification_notification-list_notification-list_module_ts")]).then(__webpack_require__.bind(__webpack_require__, /*! ./pages/notification/notification-list/notification-list.module */ 50670)).then(m => m.NotificationListPageModule)
}, {
  path: 'cupones',
  loadChildren: () => Promise.all(/*! import() */[__webpack_require__.e("default-src_app_pages_tab-cupones_cupones_cupones-d_cupones-d_page_ts"), __webpack_require__.e("default-src_app_pages_tab-cupones_cupones_cupones-v_cupones-v_page_ts"), __webpack_require__.e("default-src_app_pages_tab-cupones_cupones_cupones_module_ts"), __webpack_require__.e("src_app_shared_shared_module_ts-_1ac11")]).then(__webpack_require__.bind(__webpack_require__, /*! ./pages/tab-cupones/cupones/cupones.module */ 14082)).then(m => m.CuponesPageModule)
}, {
  path: 'carrier',
  loadChildren: () => __webpack_require__.e(/*! import() */ "src_app_pages_sales_carrier_carrier_module_ts").then(__webpack_require__.bind(__webpack_require__, /*! ./pages/sales/carrier/carrier.module */ 28899)).then(m => m.CarrierPageModule)
}, {
  path: 'banks',
  loadChildren: () => __webpack_require__.e(/*! import() */ "src_app_pages_buy-report_banks_banks_module_ts").then(__webpack_require__.bind(__webpack_require__, /*! ./pages/buy-report/banks/banks.module */ 72364)).then(m => m.BanksPageModule)
}, {
  path: 'detail-sell',
  loadChildren: () => Promise.all(/*! import() */[__webpack_require__.e("common"), __webpack_require__.e("src_app_pages_reports_detail-sell_detail-sell_module_ts")]).then(__webpack_require__.bind(__webpack_require__, /*! ./pages/reports/detail-sell/detail-sell.module */ 62954)).then(m => m.DetailSellPageModule)
}, {
  path: 'consulta-ventas-usuarios',
  loadChildren: () => Promise.all(/*! import() */[__webpack_require__.e("default-src_app_components_components_module_ts"), __webpack_require__.e("default-node_modules_date-fns_esm_format_index_js-node_modules_date-fns_esm_parseISO_index_js"), __webpack_require__.e("src_app_pages_reports_consulta-ventas-usuarios_consulta-ventas-usuarios_module_ts")]).then(__webpack_require__.bind(__webpack_require__, /*! ./pages/reports/consulta-ventas-usuarios/consulta-ventas-usuarios.module */ 27074)).then(m => m.ConsultaVentasUsuariosPageModule)
}, {
  path: 'detail-report',
  loadChildren: () => Promise.all(/*! import() */[__webpack_require__.e("default-src_app_services_descargas_descargas_service_ts-src_app_shared_shared_module_ts-node_-dbef92"), __webpack_require__.e("src_app_pages_reports_detail-report_detail-report_module_ts")]).then(__webpack_require__.bind(__webpack_require__, /*! ./pages/reports/detail-report/detail-report.module */ 76222)).then(m => m.DetailReportPageModule)
}, {
  path: 'notification-push',
  loadChildren: () => __webpack_require__.e(/*! import() */ "src_app_pages_notification_notification-push_notification-push_module_ts").then(__webpack_require__.bind(__webpack_require__, /*! ./pages/notification/notification-push/notification-push.module */ 25726)).then(m => m.NotificationPushPageModule)
}, {
  path: 'nip3',
  loadChildren: () => __webpack_require__.e(/*! import() */ "src_app_pages_user_nip3_nip3_module_ts").then(__webpack_require__.bind(__webpack_require__, /*! ./pages/user/nip3/nip3.module */ 43072)).then(m => m.Nip3PageModule)
}, {
  path: 'token',
  loadChildren: () => Promise.all(/*! import() */[__webpack_require__.e("default-src_app_services_chatwoot_chatwoot_service_ts-src_app_shared_shared_module_ts"), __webpack_require__.e("src_app_pages_user_token_token_module_ts")]).then(__webpack_require__.bind(__webpack_require__, /*! ./pages/user/token/token.module */ 72022)).then(m => m.TokenPageModule)
}, {
  path: 'configura-comisiones',
  loadChildren: () => __webpack_require__.e(/*! import() */ "src_app_pages_user_configura-comisiones_configura-comisiones_module_ts").then(__webpack_require__.bind(__webpack_require__, /*! ./pages/user/configura-comisiones/configura-comisiones.module */ 97224)).then(m => m.ConfiguraComisionesPageModule)
}, {
  path: 'mi-perfil',
  loadChildren: () => Promise.all(/*! import() */[__webpack_require__.e("default-src_app_shared_shared_module_ts-node_modules_capacitor_camera_dist_esm_index_js"), __webpack_require__.e("src_app_pages_user_mi-perfil_mi-perfil_module_ts")]).then(__webpack_require__.bind(__webpack_require__, /*! ./pages/user/mi-perfil/mi-perfil.module */ 88802)).then(m => m.MiPerfilPageModule)
}, {
  path: 'mi-red',
  loadChildren: () => __webpack_require__.e(/*! import() */ "src_app_pages_user_mi-red_mi-red_module_ts").then(__webpack_require__.bind(__webpack_require__, /*! ./pages/user/mi-red/mi-red.module */ 38108)).then(m => m.MiRedPageModule)
}, {
  path: 'misdatos-fiscales',
  loadChildren: () => __webpack_require__.e(/*! import() */ "src_app_pages_user_misdatos-fiscales_misdatos-fiscales_module_ts").then(__webpack_require__.bind(__webpack_require__, /*! ./pages/user/misdatos-fiscales/misdatos-fiscales.module */ 69178)).then(m => m.MisdatosFiscalesPageModule)
}, {
  path: 'configura-factura',
  loadChildren: () => __webpack_require__.e(/*! import() */ "src_app_pages_user_configura-factura_configura-factura_module_ts").then(__webpack_require__.bind(__webpack_require__, /*! ./pages/user/configura-factura/configura-factura.module */ 65342)).then(m => m.ConfiguraFacturaPageModule)
}, {
  path: 'users',
  loadChildren: () => __webpack_require__.e(/*! import() */ "src_app_pages_user_users_users_module_ts").then(__webpack_require__.bind(__webpack_require__, /*! ./pages/user/users/users.module */ 21046)).then(m => m.UsersPageModule)
},
// PRINTERS_ROUTE_START (impresion Bluetooth: SOLO Android; compilar.sh la comenta para iOS)
{
  path: 'printers',
  loadChildren: () => __webpack_require__.e(/*! import() */ "src_app_pages_printers_printers_module_ts").then(__webpack_require__.bind(__webpack_require__, /*! ./pages/printers/printers.module */ 31538)).then(m => m.PrintersPageModule)
},
// PRINTERS_ROUTE_END
{
  path: 'bienvenida',
  loadChildren: () => __webpack_require__.e(/*! import() */ "src_app_pages_empresa-breadcrumb_bienvenida_bienvenida_module_ts").then(__webpack_require__.bind(__webpack_require__, /*! ./pages/empresa-breadcrumb/bienvenida/bienvenida.module */ 29222)).then(m => m.BienvenidaPageModule)
}, {
  path: 'confirmar-venta',
  loadChildren: () => __webpack_require__.e(/*! import() */ "src_app_pages_sales_confirmar-venta_confirmar-venta_module_ts").then(__webpack_require__.bind(__webpack_require__, /*! ./pages/sales/confirmar-venta/confirmar-venta.module */ 93731)).then(m => m.ConfirmarVentaPageModule)
}, {
  path: 'file',
  loadChildren: () => Promise.all(/*! import() */[__webpack_require__.e("default-src_app_shared_shared_module_ts-node_modules_capacitor_camera_dist_esm_index_js"), __webpack_require__.e("src_app_pages_buy-report_file_file_module_ts")]).then(__webpack_require__.bind(__webpack_require__, /*! ./pages/buy-report/file/file.module */ 76558)).then(m => m.FilePageModule)
}, {
  path: 'form-report',
  loadChildren: () => Promise.all(/*! import() */[__webpack_require__.e("default-node_modules_date-fns_esm_format_index_js-node_modules_date-fns_esm_parseISO_index_js"), __webpack_require__.e("common"), __webpack_require__.e("src_app_pages_buy-report_form-report_form-report_module_ts")]).then(__webpack_require__.bind(__webpack_require__, /*! ./pages/buy-report/form-report/form-report.module */ 97820)).then(m => m.FormReportPageModule)
}, {
  path: 'payment-type',
  loadChildren: () => __webpack_require__.e(/*! import() */ "src_app_pages_buy-report_payment-type_payment-type_module_ts").then(__webpack_require__.bind(__webpack_require__, /*! ./pages/buy-report/payment-type/payment-type.module */ 87828)).then(m => m.PaymentTypePageModule)
}, {
  path: 'rfc',
  loadChildren: () => __webpack_require__.e(/*! import() */ "src_app_pages_buy-report_rfc_rfc_module_ts").then(__webpack_require__.bind(__webpack_require__, /*! ./pages/buy-report/rfc/rfc.module */ 11880)).then(m => m.RfcPageModule)
}, {
  path: 'form-report-modal',
  loadChildren: () => __webpack_require__.e(/*! import() */ "src_app_pages_buy-report_form-report-modal_form-report-modal_module_ts").then(__webpack_require__.bind(__webpack_require__, /*! ./pages/buy-report/form-report-modal/form-report-modal.module */ 54292)).then(m => m.FormReportModalPageModule)
}, {
  path: 'confirm-report',
  loadChildren: () => Promise.all(/*! import() */[__webpack_require__.e("common"), __webpack_require__.e("src_app_pages_buy-report_confirm-report_confirm-report_module_ts")]).then(__webpack_require__.bind(__webpack_require__, /*! ./pages/buy-report/confirm-report/confirm-report.module */ 76928)).then(m => m.ConfirmReportPageModule)
}, {
  path: 'datos',
  loadChildren: () => Promise.all(/*! import() */[__webpack_require__.e("common"), __webpack_require__.e("src_app_pages_sales_datos_datos_module_ts")]).then(__webpack_require__.bind(__webpack_require__, /*! ./pages/sales/datos/datos.module */ 55495)).then(m => m.DatosPageModule)
}, {
  path: 'terminos',
  loadChildren: () => __webpack_require__.e(/*! import() */ "src_app_pages_terminos_terminos_module_ts").then(__webpack_require__.bind(__webpack_require__, /*! ./pages/terminos/terminos.module */ 89798)).then(m => m.TerminosPageModule)
}, {
  path: 'tab-cupones',
  loadChildren: () => __webpack_require__.e(/*! import() */ "src_app_pages_tab-cupones_tab-cupones_module_ts").then(__webpack_require__.bind(__webpack_require__, /*! ./pages/tab-cupones/tab-cupones.module */ 42918)).then(m => m.TabCuponesPageModule)
}, {
  path: 'datos-empresa',
  loadChildren: () => Promise.all(/*! import() */[__webpack_require__.e("default-src_app_shared_shared_module_ts-node_modules_capacitor_camera_dist_esm_index_js"), __webpack_require__.e("default-src_app_services_google-maps_google-maps_service_ts-src_app_services_utils_breadcrum--feef13"), __webpack_require__.e("src_app_pages_empresa-breadcrumb_datos-empresa_datos-empresa_module_ts")]).then(__webpack_require__.bind(__webpack_require__, /*! ./pages/empresa-breadcrumb/datos-empresa/datos-empresa.module */ 83890)).then(m => m.DatosEmpresaPageModule)
}, {
  path: 'ticket-empresa',
  loadChildren: () => __webpack_require__.e(/*! import() */ "src_app_pages_empresa-breadcrumb_ticket-empresa_ticket-empresa_module_ts").then(__webpack_require__.bind(__webpack_require__, /*! ./pages/empresa-breadcrumb/ticket-empresa/ticket-empresa.module */ 95224)).then(m => m.TicketEmpresaPageModule)
}, {
  path: 'facturacion-empresa',
  loadChildren: () => Promise.all(/*! import() */[__webpack_require__.e("default-src_app_services_utils_breadcrum-empresa_ts-node_modules_awesome-cordova-plugins_choo-117fea"), __webpack_require__.e("src_app_pages_empresa-breadcrumb_facturacion-empresa_facturacion-empresa_module_ts")]).then(__webpack_require__.bind(__webpack_require__, /*! ./pages/empresa-breadcrumb/facturacion-empresa/facturacion-empresa.module */ 2082)).then(m => m.FacturacionEmpresaPageModule)
}, {
  path: 'detail-report-invoice',
  loadChildren: () => __webpack_require__.e(/*! import() */ "src_app_pages_reports_detail-report-invoice_detail-report-invoice_module_ts").then(__webpack_require__.bind(__webpack_require__, /*! ./pages/reports/detail-report-invoice/detail-report-invoice.module */ 1802)).then(m => m.DetailReportInvoicePageModule)
}, {
  path: 'consta-venta-filtro',
  loadChildren: () => __webpack_require__.e(/*! import() */ "src_app_pages_reports_consta-venta-filtro_consta-venta-filtro_module_ts").then(__webpack_require__.bind(__webpack_require__, /*! ./pages/reports/consta-venta-filtro/consta-venta-filtro.module */ 92334)).then(m => m.ConstaVentaFiltroPageModule)
}, {
  path: 'add-users',
  loadChildren: () => Promise.all(/*! import() */[__webpack_require__.e("default-src_app_components_components_module_ts"), __webpack_require__.e("default-src_app_pages_user_users_add-users_add-users_module_ts"), __webpack_require__.e("src_app_shared_shared_module_ts-_1ac12")]).then(__webpack_require__.bind(__webpack_require__, /*! ./pages/user/users/add-users/add-users.module */ 64495)).then(m => m.AddUsersPageModule)
}, {
  path: 'help',
  loadChildren: () => Promise.all(/*! import() */[__webpack_require__.e("default-src_app_components_components_module_ts"), __webpack_require__.e("default-src_app_services_chatwoot_chatwoot_service_ts-src_app_shared_shared_module_ts"), __webpack_require__.e("src_app_pages_help_help_module_ts")]).then(__webpack_require__.bind(__webpack_require__, /*! ./pages/help/help.module */ 22222)).then(m => m.HelpPageModule)
}, {
  path: 'help-videos',
  loadChildren: () => Promise.all(/*! import() */[__webpack_require__.e("common"), __webpack_require__.e("src_app_pages_help-videos_help-videos_module_ts")]).then(__webpack_require__.bind(__webpack_require__, /*! ./pages/help-videos/help-videos.module */ 9210)).then(m => m.HelpVideosPageModule)
}, {
  path: 'help-videos-modal',
  loadChildren: () => Promise.all(/*! import() */[__webpack_require__.e("common"), __webpack_require__.e("src_app_pages_help-videos-modal_help-videos-modal_module_ts")]).then(__webpack_require__.bind(__webpack_require__, /*! ./pages/help-videos-modal/help-videos-modal.module */ 79966)).then(m => m.HelpVideosModalPageModule)
}, {
  path: 'calendar-modal',
  loadChildren: () => Promise.all(/*! import() */[__webpack_require__.e("default-node_modules_date-fns_esm_format_index_js-node_modules_date-fns_esm_parseISO_index_js"), __webpack_require__.e("common"), __webpack_require__.e("src_app_pages_calendar-modal_calendar-modal_module_ts")]).then(__webpack_require__.bind(__webpack_require__, /*! ./pages/calendar-modal/calendar-modal.module */ 73612)).then(m => m.CalendarModalPageModule)
}, {
  path: 'help-faq',
  loadChildren: () => __webpack_require__.e(/*! import() */ "src_app_pages_help-faq_help-faq_module_ts").then(__webpack_require__.bind(__webpack_require__, /*! ./pages/help-faq/help-faq.module */ 6508)).then(m => m.HelpFaqPageModule)
}, {
  path: 'cuponera',
  loadChildren: () => Promise.all(/*! import() */[__webpack_require__.e("default-src_app_components_components_module_ts"), __webpack_require__.e("src_app_pages_cuponera_cuponera_module_ts")]).then(__webpack_require__.bind(__webpack_require__, /*! ./pages/cuponera/cuponera.module */ 79858)).then(m => m.CuponeraPageModule)
}, {
  path: 'cuponera-terminos',
  loadChildren: () => __webpack_require__.e(/*! import() */ "src_app_pages_cuponera-terminos_cuponera-terminos_module_ts").then(__webpack_require__.bind(__webpack_require__, /*! ./pages/cuponera-terminos/cuponera-terminos.module */ 3766)).then(m => m.CuponeraTerminosPageModule)
}, {
  path: 'favorites',
  loadChildren: () => Promise.all(/*! import() */[__webpack_require__.e("default-src_app_components_components_module_ts"), __webpack_require__.e("src_app_pages_favorites_favorites_module_ts")]).then(__webpack_require__.bind(__webpack_require__, /*! ./pages/favorites/favorites.module */ 7794)).then(m => m.FavoritesPageModule)
}, {
  path: 'saldo-minimo',
  loadChildren: () => __webpack_require__.e(/*! import() */ "src_app_pages_saldo-minimo_saldo-minimo_module_ts").then(__webpack_require__.bind(__webpack_require__, /*! ./pages/saldo-minimo/saldo-minimo.module */ 13950)).then(m => m.SaldoMinimoPageModule)
}, {
  path: 'recarga-programada',
  loadChildren: () => __webpack_require__.e(/*! import() */ "src_app_pages_recarga-programada_recarga-programada_module_ts").then(__webpack_require__.bind(__webpack_require__, /*! ./pages/recarga-programada/recarga-programada.module */ 8236)).then(m => m.RecargaProgramadaPageModule)
}, {
  path: 'programada-nueva',
  loadChildren: () => Promise.all(/*! import() */[__webpack_require__.e("default-node_modules_date-fns_esm_format_index_js-node_modules_date-fns_esm_parseISO_index_js"), __webpack_require__.e("default-node_modules_date-fns_esm_addMonths_index_js-node_modules_date-fns_esm_parse_index_js"), __webpack_require__.e("default-src_app_pages_recarga-programada_nuevo_nuevo-routing_module_ts"), __webpack_require__.e("src_app_shared_solo-numeros_directive_ts-_5c230")]).then(__webpack_require__.bind(__webpack_require__, /*! ./pages/recarga-programada/nuevo/nuevo-routing.module */ 85582)).then(m => m.NuevoPageRoutingModule)
}, {
  path: 'programada-detalle',
  loadChildren: () => Promise.all(/*! import() */[__webpack_require__.e("default-node_modules_date-fns_esm_format_index_js-node_modules_date-fns_esm_parseISO_index_js"), __webpack_require__.e("default-node_modules_date-fns_esm_addMonths_index_js-node_modules_date-fns_esm_parse_index_js"), __webpack_require__.e("default-src_app_pages_recarga-programada_detalle_detalle-routing_module_ts"), __webpack_require__.e("src_app_shared_solo-numeros_directive_ts-_5c231")]).then(__webpack_require__.bind(__webpack_require__, /*! ./pages/recarga-programada//detalle/detalle-routing.module */ 68590)).then(m => m.DetallePageRoutingModule)
}, {
  path: 'metodo-pago',
  loadChildren: () => Promise.all(/*! import() */[__webpack_require__.e("default-src_app_shared_shared_module_ts-node_modules_capacitor_camera_dist_esm_index_js"), __webpack_require__.e("src_app_pages_empresa-breadcrumb_metodo-pago_metodo-pago_module_ts")]).then(__webpack_require__.bind(__webpack_require__, /*! ./pages/empresa-breadcrumb/metodo-pago/metodo-pago.module */ 80414)).then(m => m.MetodoPagoPageModule)
}, {
  path: 'solicitud',
  loadChildren: () => Promise.all(/*! import() */[__webpack_require__.e("default-src_app_shared_shared_module_ts-node_modules_capacitor_camera_dist_esm_index_js"), __webpack_require__.e("default-src_app_services_google-maps_google-maps_service_ts-src_app_services_utils_breadcrum--feef13"), __webpack_require__.e("src_app_pages_empresa-breadcrumb_solicitud_solicitud_module_ts")]).then(__webpack_require__.bind(__webpack_require__, /*! ./pages/empresa-breadcrumb/solicitud/solicitud.module */ 30074)).then(m => m.SolicitudPageModule)
}, {
  path: 'change-password',
  loadChildren: () => __webpack_require__.e(/*! import() */ "src_app_pages_user_forgot-password_change-password_change-password_module_ts").then(__webpack_require__.bind(__webpack_require__, /*! ./pages/user/forgot-password/change-password/change-password.module */ 54894)).then(m => m.ChangePasswordPageModule)
}, {
  path: 'invitations',
  loadChildren: () => Promise.all(/*! import() */[__webpack_require__.e("common"), __webpack_require__.e("src_app_pages_invitations_invitations_module_ts")]).then(__webpack_require__.bind(__webpack_require__, /*! ./pages/invitations/invitations.module */ 7882)).then(m => m.InvitationsPageModule)
}, {
  path: 'two-fa',
  loadChildren: () => Promise.all(/*! import() */[__webpack_require__.e("common"), __webpack_require__.e("src_app_pages_user_two-fa_two-fa_module_ts")]).then(__webpack_require__.bind(__webpack_require__, /*! ./pages/user/two-fa/two-fa.module */ 88156)).then(m => m.TwoFaPageModule)
}, {
  path: 'editar-perfil',
  loadChildren: () => __webpack_require__.e(/*! import() */ "src_app_pages_user_editar-perfil_editar-perfil_module_ts").then(__webpack_require__.bind(__webpack_require__, /*! ./pages/user/editar-perfil/editar-perfil.module */ 73046)).then(m => m.EditarPerfilPageModule)
}];
class AppRoutingModule {}
_AppRoutingModule = AppRoutingModule;
_AppRoutingModule.ɵfac = function AppRoutingModule_Factory(t) {
  return new (t || _AppRoutingModule)();
};
_AppRoutingModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_0__["ɵɵdefineNgModule"]({
  type: _AppRoutingModule
});
_AppRoutingModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_0__["ɵɵdefineInjector"]({
  imports: [_angular_router__WEBPACK_IMPORTED_MODULE_1__.RouterModule.forRoot(routes, {
    preloadingStrategy: _angular_router__WEBPACK_IMPORTED_MODULE_1__.NoPreloading
  }), _angular_router__WEBPACK_IMPORTED_MODULE_1__.RouterModule]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_0__["ɵɵsetNgModuleScope"](AppRoutingModule, {
    imports: [_angular_router__WEBPACK_IMPORTED_MODULE_1__.RouterModule],
    exports: [_angular_router__WEBPACK_IMPORTED_MODULE_1__.RouterModule]
  });
})();

/***/ }),

/***/ 20092:
/*!**********************************!*\
  !*** ./src/app/app.component.ts ***!
  \**********************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

"use strict";
__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   AppComponent: () => (/* binding */ AppComponent)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_20__ = __webpack_require__(/*! @ionic/angular */ 37401);
/* harmony import */ var _capacitor_splash_screen__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @capacitor/splash-screen */ 7661);
/* harmony import */ var _environments_environment__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ../environments/environment */ 45312);
/* harmony import */ var _pages_notification_notification_push_notification_push_page__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! ./pages/notification/notification-push/notification-push.page */ 63073);
/* harmony import */ var rxjs__WEBPACK_IMPORTED_MODULE_17__ = __webpack_require__(/*! rxjs */ 19240);
/* harmony import */ var ts_md5__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! ts-md5 */ 96466);
/* harmony import */ var _capacitor_community_firebase_analytics__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! @capacitor-community/firebase-analytics */ 36983);
/* harmony import */ var _capacitor_community_facebook_login__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! @capacitor-community/facebook-login */ 49571);
/* harmony import */ var _capacitor_network__WEBPACK_IMPORTED_MODULE_7__ = __webpack_require__(/*! @capacitor/network */ 5477);
/* harmony import */ var _services_session_rutas_sin_sesion__WEBPACK_IMPORTED_MODULE_8__ = __webpack_require__(/*! ./services/session/rutas-sin-sesion */ 33892);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_16__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _ionic_storage_angular__WEBPACK_IMPORTED_MODULE_18__ = __webpack_require__(/*! @ionic/storage-angular */ 60850);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_19__ = __webpack_require__(/*! @ionic/angular */ 78205);
/* harmony import */ var src_app_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_9__ = __webpack_require__(/*! src/app/services/auth-service/auth-service */ 74154);
/* harmony import */ var _services_auth_service_events_service__WEBPACK_IMPORTED_MODULE_10__ = __webpack_require__(/*! ./services/auth-service/events.service */ 97570);
/* harmony import */ var _ngx_translate_core__WEBPACK_IMPORTED_MODULE_21__ = __webpack_require__(/*! @ngx-translate/core */ 90852);
/* harmony import */ var _services_utils_common_utils__WEBPACK_IMPORTED_MODULE_11__ = __webpack_require__(/*! ./services/utils/common-utils */ 31860);
/* harmony import */ var _services_crashlytics_crashlytics_service__WEBPACK_IMPORTED_MODULE_12__ = __webpack_require__(/*! ./services/crashlytics/crashlytics.service */ 93525);
/* harmony import */ var _services_push_push_service__WEBPACK_IMPORTED_MODULE_13__ = __webpack_require__(/*! ./services/push/push.service */ 16735);
/* harmony import */ var _services_app_check_app_check_service__WEBPACK_IMPORTED_MODULE_14__ = __webpack_require__(/*! ./services/app-check/app-check.service */ 80041);
/* harmony import */ var _services_ui_zona_segura_service__WEBPACK_IMPORTED_MODULE_15__ = __webpack_require__(/*! ./services/ui/zona-segura.service */ 27823);
/* harmony import */ var _angular_common__WEBPACK_IMPORTED_MODULE_22__ = __webpack_require__(/*! @angular/common */ 60316);

var _AppComponent;






















const _c0 = ["content"];
const _c1 = a0 => ({
  active: a0
});
const _c2 = () => [0.1, 0.5, 1];
function AppComponent_ion_item_10_Template(rf, ctx) {
  if (rf & 1) {
    const _r1 = _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](0, "ion-item", 4);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵlistener"]("click", function AppComponent_ion_item_10_Template_ion_item_click_0_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵrestoreView"](_r1);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵresetView"](ctx_r1.goToPageByName("negocio"));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelement"](1, "ion-icon", 19);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](2, "p", 20);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵpipe"](4, "translate");
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](5, "b", 21);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtext"](6);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementEnd"]()()();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtextInterpolate1"]("", _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵpipeBind1"](4, 6, "MENU.BUSINESS"), " ");
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵclassMapInterpolate1"]("color-progreso", ctx_r1.progresoWizard < 50 ? "-rojo" : ctx_r1.progresoWizard == 100 ? "-verde" : "-amarillo", "");
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵproperty"]("ngClass", "comisionstyle-" + ctx_r1.application);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtextInterpolate1"]("", ctx_r1.progresoWizard, "%");
  }
}
function AppComponent_ion_item_11_Template(rf, ctx) {
  if (rf & 1) {
    const _r3 = _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](0, "ion-item", 4);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵlistener"]("click", function AppComponent_ion_item_11_Template_ion_item_click_0_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵrestoreView"](_r3);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵresetView"](ctx_r1.goToPageByName("miRed"));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelement"](1, "ion-icon", 22);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](2, "p", 6);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵpipe"](4, "translate");
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtextInterpolate"](_angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵpipeBind1"](4, 1, "MENU.NETWORK"));
  }
}
function AppComponent_ion_item_12_Template(rf, ctx) {
  if (rf & 1) {
    const _r4 = _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](0, "ion-item", 4);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵlistener"]("click", function AppComponent_ion_item_12_Template_ion_item_click_0_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵrestoreView"](_r4);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵresetView"](ctx_r1.goToPageByName("programadas"));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelement"](1, "ion-icon", 23);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](2, "p", 6);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵpipe"](4, "translate");
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtextInterpolate"](_angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵpipeBind1"](4, 1, "MENU.SCHEDULE"));
  }
}
function AppComponent_ion_list_19_ion_item_1_Template(rf, ctx) {
  if (rf & 1) {
    const _r5 = _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](0, "ion-item", 26);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵlistener"]("click", function AppComponent_ion_list_19_ion_item_1_Template_ion_item_click_0_listener() {
      const p_r6 = _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵrestoreView"](_r5).$implicit;
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵnextContext"](2);
      return _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵresetView"](ctx_r1.openPage(p_r6.page));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](1, "p", 27);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    const p_r6 = ctx.$implicit;
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtextInterpolate"](p_r6.title);
  }
}
function AppComponent_ion_list_19_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](0, "ion-list", 24);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtemplate"](1, AppComponent_ion_list_19_ion_item_1_Template, 3, 1, "ion-item", 25);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵproperty"]("ngForOf", ctx_r1.subConfig);
  }
}
function AppComponent_ion_item_20_Template(rf, ctx) {
  if (rf & 1) {
    const _r7 = _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](0, "ion-item", 4);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵlistener"]("click", function AppComponent_ion_item_20_Template_ion_item_click_0_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵrestoreView"](_r7);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵresetView"](ctx_r1.goToPageByName("invitacion"));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelement"](1, "ion-icon", 28);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](2, "p", 6);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtext"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵpipe"](4, "translate");
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementEnd"]()();
  }
  if (rf & 2) {
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"](3);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtextInterpolate"](_angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵpipeBind1"](4, 1, "MENU.INVITATIONS"));
  }
}
function AppComponent_ng_template_46_ion_label_4_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](0, "ion-label", 36);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtext"](1, "Preferencias");
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementEnd"]();
  }
}
function AppComponent_ng_template_46_ng_container_5_Template(rf, ctx) {
  if (rf & 1) {
    const _r9 = _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementContainerStart"](0);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelement"](1, "hr");
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](2, "p", 37);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtext"](3, "Duraci\u00F3n de Sesi\u00F3n:");
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](4, "ion-item", 38)(5, "ion-select", 39, 0);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵlistener"]("ionChange", function AppComponent_ng_template_46_ng_container_5_Template_ion_select_ionChange_5_listener($event) {
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵrestoreView"](_r9);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵnextContext"](2);
      return _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵresetView"](ctx_r1.changeSessionTime($event));
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](7, "ion-select-option", 40);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtext"](8, "15 Minutos");
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](9, "ion-select-option", 40);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtext"](10, "1 Hora");
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](11, "ion-select-option", 41);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtext"](12, "4 Horas");
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](13, "ion-select-option", 41);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtext"](14, "8 Horas");
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementEnd"]()()();
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementContainerEnd"]();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵnextContext"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"](5);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵproperty"]("value", ctx_r1.sestimemod);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵproperty"]("value", 900000);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵproperty"]("value", 3600000);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵproperty"]("value", 14400000);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"](2);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵproperty"]("value", 28800000);
  }
}
function AppComponent_ng_template_46_Template(rf, ctx) {
  if (rf & 1) {
    const _r8 = _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵgetCurrentView"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](0, "div", 29)(1, "ion-card")(2, "ion-button", 30);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵlistener"]("click", function AppComponent_ng_template_46_Template_ion_button_click_2_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵrestoreView"](_r8);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵresetView"](ctx_r1.dismissdragger());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelement"](3, "ion-icon", 31);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtemplate"](4, AppComponent_ng_template_46_ion_label_4_Template, 2, 0, "ion-label", 32)(5, AppComponent_ng_template_46_ng_container_5_Template, 15, 5, "ng-container", 33);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](6, "div", 34)(7, "ion-button", 35);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵlistener"]("click", function AppComponent_ng_template_46_Template_ion_button_click_7_listener() {
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵrestoreView"](_r8);
      const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵnextContext"]();
      return _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵresetView"](ctx_r1.savePrefe());
    });
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtext"](8, "Guardar");
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementEnd"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelement"](9, "br");
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementEnd"]()()();
  }
  if (rf & 2) {
    const ctx_r1 = _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"](4);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵproperty"]("ngIf", !ctx_r1.banderaSesion);
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵproperty"]("ngIf", ctx_r1.banderaSesion);
  }
}
class AppComponent {
  constructor(storage, platform, menuCtrl, alertCtrl, modalCtrl, authService, toastController, navCtrl, events, translate, utilsProvider, loadingCtrl, crashlytics, pushService, appCheck, zonaSegura) {
    this.storage = storage;
    this.platform = platform;
    this.menuCtrl = menuCtrl;
    this.alertCtrl = alertCtrl;
    this.modalCtrl = modalCtrl;
    this.authService = authService;
    this.toastController = toastController;
    this.navCtrl = navCtrl;
    this.events = events;
    this.translate = translate;
    this.utilsProvider = utilsProvider;
    this.loadingCtrl = loadingCtrl;
    this.crashlytics = crashlytics;
    this.pushService = pushService;
    this.appCheck = appCheck;
    this.zonaSegura = zonaSegura;
    this.application = _environments_environment__WEBPACK_IMPORTED_MODULE_2__.environment.APPLICATION;
    this.modalSheet = false;
    this.modalLanguage = false;
    this.shownGroup = null;
    this.subConfig = [];
    this.iconcon = [];
    this.return = '';
    this.numIntentos = 0;
    // Bandera para mostrar solo sesion en preferencias
    this.banderaSesion = false;
    this.paginasGoTo = {
      terminos: "/terminos",
      help: "/help",
      comision: "/configura-comisiones",
      perfil: "/mi-perfil",
      miRed: "/mi-red",
      misFavoritos: "/favorites",
      programadas: "/recarga-programada",
      datosFiscales: "/misdatos-fiscales",
      factura: "/configura-factura",
      users: "/users",
      impresora: "/printers",
      negocio: "/bienvenida",
      invitacion: "/invitations"
    };
    this.progresoWizard = 5;
    this.tipoUsuario = 2;
    this.currentversion = _environments_environment__WEBPACK_IMPORTED_MODULE_2__.environment.VERSION;
    this.showDeleteAccount = false;
    this.storage.create();
    this.zonaSegura.iniciar(); // encabezados fuera de la barra de estado (Android 15, ver el servicio)
    this.validSession();
    this.inicializar();
    this.initAnalytics();
    this.ctrlBackButton();
    this.initializeApp();
    this.listenerNetwork();
    this.SessionSub = (0,rxjs__WEBPACK_IMPORTED_MODULE_17__.interval)(180000).subscribe(x => {
      this.numIntentos += 1;
      if (!_services_session_rutas_sin_sesion__WEBPACK_IMPORTED_MODULE_8__.RUTAS_SIN_SESION.includes(this.routerOutlet.activatedView.url)) this.authService.checkSession();
    });
    this.getData();
  }
  initializeApp() {
    // App.addListener('appUrlOpen', (event: URLOpenListenerEvent) => {
    //   this.zone.run(() => {
    //     // Example url: app://open.mobile.taecel/login
    //     // slug = /login
    //     const slug = event.url.split("."+this.application).pop();
    //     if (slug) {
    //       this.navCtrl.navigateRoot(slug);
    //     }
    //   });
    // });
  }
  listenerNetwork() {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      _capacitor_network__WEBPACK_IMPORTED_MODULE_7__.Network.addListener('networkStatusChange', /*#__PURE__*/function () {
        var _ref = (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (status) {
          if (!status.connected) {
            console.log("Sin conexión a internet");
            const toast = yield _this.toastController.create({
              message: "Sin acceso a internet, verfique su conexión",
              duration: 3000
            });
            yield toast.present();
          }
        });
        return function (_x) {
          return _ref.apply(this, arguments);
        };
      }());
    })();
  }
  inicializar() {
    this.distribuidor = "1";
    this.iconcon = _environments_environment__WEBPACK_IMPORTED_MODULE_2__.environment.ICONSNEW;
    this.iniciarPush();
    this.platform.ready().then(() => {
      this.appCheck.iniciar();
      setTimeout(() => {
        _capacitor_splash_screen__WEBPACK_IMPORTED_MODULE_1__.SplashScreen.hide();
      }, 1200);
    });
  }
  initAnalytics() {
    var _this2 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const fb_app_id = _environments_environment__WEBPACK_IMPORTED_MODULE_2__.environment.FB_APP_ID;
      if (_this2.application != 'pagolatino') {
        yield Promise.all([_capacitor_community_facebook_login__WEBPACK_IMPORTED_MODULE_6__.FacebookLogin.initialize({
          appId: fb_app_id,
          autoLogAppEvents: true
        }), _capacitor_community_facebook_login__WEBPACK_IMPORTED_MODULE_6__.FacebookLogin.setAutoLogAppEventsEnabled({
          enabled: true
        }), _capacitor_community_facebook_login__WEBPACK_IMPORTED_MODULE_6__.FacebookLogin.setAdvertiserIDCollectionEnabled({
          enabled: true
        })]);
        if (_this2.platform.is('ios')) {
          yield _capacitor_community_facebook_login__WEBPACK_IMPORTED_MODULE_6__.FacebookLogin.setAdvertiserTrackingEnabled({
            enabled: true
          });
        }
      }
      yield _this2.crashlytics.setEnabled(true);
      if (_this2.platform.is('capacitor')) {
        yield _capacitor_community_firebase_analytics__WEBPACK_IMPORTED_MODULE_5__.FirebaseAnalytics.setCollectionEnabled({
          enabled: true
        });
        yield _capacitor_community_firebase_analytics__WEBPACK_IMPORTED_MODULE_5__.FirebaseAnalytics.setConsent();
      }
    })();
  }
  // Valida si existe una sesion activa
  validSession() {
    var _this3 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const [key, nip, codeAct, sessionLimit, twoFaAct] = yield Promise.all([_this3.storage.get('key'), _this3.storage.get('nipc'), _this3.storage.get('codeAct'), _this3.storage.get('session_limit'), _this3.storage.get('twoFaAct')]);
      if (codeAct) {
        _this3.navCtrl.navigateRoot("/token", {
          animated: true,
          animationDirection: "forward",
          queryParams: {
            origin: 'validSession'
          }
        });
      } else if (twoFaAct) {
        _this3.navCtrl.navigateRoot("/two-fa", {
          animated: true,
          animationDirection: "forward"
        });
      } else if (sessionLimit != null && sessionLimit != undefined) {
        // [seguridad] eliminado log de KEY+NIP (PII/credenciales en consola)
        const data_Key = key ? "true" : "false";
        const data_nip = nip ? "true" : "false";
        const active = data_Key.toString() + data_nip.toString();
        console.log("SESION: ", active);
        switch (active) {
          case "truetrue":
            _this3.navCtrl.navigateRoot("/inicio");
            break;
          case "falsefalse":
            yield _this3.authService.checkSession();
            break;
          case "truefalse":
            _this3.navCtrl.navigateRoot("/home");
            break;
        }
      } else {
        const data_session = sessionLimit ? true : false;
        console.log("Session_L: ", data_session);
        if (data_session) _this3.navCtrl.navigateRoot("/inicio");else _this3.authService.checkSession();
      }
    })();
  }
  ctrlBackButton() {
    var _this4 = this;
    this.platform.ready().then(() => {
      this.platform.backButton.subscribeWithPriority(10, /*#__PURE__*/(0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
        // console.log("URL actual:", this.routerOutlet.activatedView.url);
        switch (_this4.routerOutlet.activatedView.url) {
          case "/inicio":
          case "/home":
            if (window.confirm('¿Seguro que desea salir de la aplicación?')) navigator['app'].exitApp();
            break;
          case "/signup":
            _this4.navCtrl.navigateRoot("/home");
            break;
          case "/mi-red":
          case "/consulta-ventas":
          case "/users":
          case "/misdatos-fiscales":
          case "/ventas":
          case "/mi-perfil":
          case "/recarga-programada":
            _this4.navCtrl.navigateRoot("/inicio");
            break;
          case "/detail-sell":
            const detailSellPage = _this4.routerOutlet.activatedView.ref;
            if (detailSellPage) detailSellPage.instance.goBack();
            break;
          case "/nip":
          case "/nip2":
          case "/nip3":
          case "/advice-nip":
          case "/printers/print":
          case "/token":
          case "/two-fa":
            console.log("NO BACK");
            break;
          default:
            // Cargadores y avisos sin backdropDismiss no atienden Atrás: navegar dejaría la pantalla debajo destruida.
            if (document.querySelector('ion-loading:not(.overlay-hidden), ion-alert:not(.overlay-hidden)')) break;
            _this4.navCtrl.back();
            break;
        }
      }));
    });
  }
  // Obtiene los datos del usuario
  getData() {
    this.events.getUsuario$().subscribe(usuario => {
      this.tipoUsuario = usuario.tipo;
      this.getDataMenu();
    });
    this.events.getConfig$().subscribe(config => {
      this.comision = config.comision;
      this.progresoWizard = config.porWizard;
    });
    // this.events.getPerfil$().subscribe((perfil) => {
    // this.accountname = perfil.nombre;
    // this.avatar = perfil.avatar;
    // });
    this.events.getCuenta$().subscribe(cuenta => {
      this.distribuidor = cuenta.perfil_cuenta;
    });
  }
  // Obtiene el menu de configuracion
  getDataMenu() {
    var _this5 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const config = yield _this5.translate.get("MENU.CONFIG").toPromise();
      const commonSubConfig = [{
        title: config.COMMISIONS,
        icon: _this5.iconcon.confcomi,
        page: "/configura-comisiones"
      }, {
        title: config.TIME_SESSION,
        icon: `${_this5.iconcon.sesion_usuario}${_this5.application}.png`,
        page: "sesion"
      }, {
        title: config.CHANGE_NIP,
        icon: _this5.iconcon,
        page: "nipchange"
      }, {
        title: config.AMOUNTS,
        icon: '',
        page: "/saldo-minimo"
      }, {
        title: config.DELETE_ACCOUNT,
        icon: '',
        page: "delete"
      }];
      const users = [{
        title: config.USERS,
        icon: _this5.iconcon.usuarios_group,
        page: "/users"
      }];
      const negocio = [{
        title: "Datos Fiscales",
        icon: _this5.iconcon.datosfiscales,
        page: "/misdatos-fiscales"
      }, {
        title: "Facturacion automatica",
        icon: _this5.iconcon.facAuto,
        page: "/configura-factura"
      }];
      const printers = [{
        title: config.PRINTERS,
        icon: _this5.iconcon.printer,
        page: "/printers"
      }];
      _this5.subConfig = [...(_this5.application == 'pagolatino' || _this5.tipoUsuario == 1 ? users : []), ...(_this5.application != 'pagolatino' ? negocio : []), ...commonSubConfig, ...(!_this5.platform.is("ios") ? printers : [])];
      _this5.showDeleteAccount = _this5.tipoUsuario == 1;
    })();
  }
  goToInicio() {
    this.navCtrl.navigateRoot("/inicio");
    this.shownGroup = null;
    this.menuCtrl.close();
  }
  goToPageByName(nombrePage) {
    this.shownGroup = null;
    this.menuCtrl.close();
    this.navCtrl.navigateRoot(this.paginasGoTo[nombrePage]);
  }
  cambiarCuenta() {
    var _this6 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      _this6.menuCtrl.close();
      yield _this6.utilsProvider.cambiarCuenta();
    })();
  }
  deleteAccount() {
    var _this7 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const confirm = yield _this7.alertCtrl.create({
        header: "Eliminar Cuenta",
        message: "¿Está seguro que desea eliminar la cuenta? Esta acción eliminará su cuenta de forma permanente.",
        buttons: [{
          text: 'Cancelar',
          role: 'cancel'
        }, {
          text: "Eliminar cuenta",
          role: 'destructive',
          handler: function () {
            var _ref3 = (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
              const confirm2 = yield _this7.alertCtrl.create({
                header: "Eliminar Cuenta",
                message: "Para confirmar la eliminación de la cuenta, ingrese su NIP y motivo de eliminación.",
                inputs: [{
                  name: "nip",
                  placeholder: "Ingrese NIP:",
                  type: "tel"
                }, {
                  name: "nota",
                  placeholder: "Motivo de eliminación:",
                  type: "text",
                  cssClass: "motivo"
                }],
                buttons: [{
                  text: 'Cancelar',
                  role: 'cancel'
                }, {
                  text: "Eliminar cuenta",
                  role: 'destructive',
                  handler: function () {
                    var _ref4 = (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (data) {
                      const storedNip = yield _this7.storage.get('nipc');
                      const nip = ts_md5__WEBPACK_IMPORTED_MODULE_4__.Md5.hashStr(data.nip);
                      if (nip !== storedNip || !data.nip) {
                        _this7.utilsProvider.mensajeAlert("NIP Incorrecto", "Intente nuevamente, por favor.");
                        return;
                      } else if (!data.nota || data.nota.length < 4) {
                        _this7.utilsProvider.mensajeAlert("Motivo de Eliminación", "Debe ingresar un motivo para eliminar la cuenta mayor a 4.");
                        return;
                      }
                      // [seguridad] eliminado log del NIP ingresado (PII)
                      const loading = yield _this7.loadingCtrl.create({
                        message: "Eliminando cuenta..."
                      });
                      try {
                        loading.present();
                        const key = yield _this7.storage.get('key');
                        const res = yield _this7.authService.postData(`key=${key}&nip=${nip}&nota=${data.nota}`, 'deleteCuenta');
                        loading.dismiss();
                        _this7.menuCtrl.close();
                        console.log("Respuesta de eliminación:", res);
                        if (!res.success) {
                          _this7.utilsProvider.mensajeAlert("Error", `Error: ${res.error} - ${res.message}`);
                        } else {
                          yield _this7.authService.closeSession(false, true);
                          _this7.utilsProvider.mensajeAlert("Cuenta Eliminada", "Su cuenta ha sido eliminada correctamente.");
                        }
                      } catch (error) {
                        console.error("Error al eliminar cuenta", error);
                        loading.dismiss();
                        _this7.menuCtrl.close();
                        _this7.utilsProvider.mensajeAlert("Error", "Error al eliminar cuenta, intente nuevamente.");
                      }
                    });
                    return function handler(_x2) {
                      return _ref4.apply(this, arguments);
                    };
                  }()
                }]
              });
              yield confirm2.present();
            });
            return function handler() {
              return _ref3.apply(this, arguments);
            };
          }()
        }]
      });
      yield confirm.present();
    })();
  }
  cerrarSession() {
    this.menuCtrl.close();
    this.authService.closeSession();
  }
  iniciarPush() {
    this.pushService.recibida$.subscribe(datos => this.mostrarPush(datos));
    this.pushService.abierta$.subscribe(datos => this.mostrarPush(datos));
    this.pushService.iniciar();
  }
  mostrarPush(datos) {
    setTimeout(() => {
      this.showPush(datos).catch(error => console.log('error al mostrar la notificacion', error));
    }, 500);
  }
  showPush(data) {
    var _this8 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      if (data.tipo == "privado") {
        yield Promise.all([_this8.storage.set('notificacionesAPP', false), _this8.storage.set('notificacionesAPP_time', false)]);
      }
      const modal = yield _this8.modalCtrl.create({
        component: _pages_notification_notification_push_notification_push_page__WEBPACK_IMPORTED_MODULE_3__.NotificationPushPage,
        componentProps: {
          fecha: "Enviado " + data.fecha,
          token: data.token,
          title: data.titulo,
          leido: data.leido,
          description: data.descripcion,
          imagenURL: data.imagenURL,
          tipo: data.tipo
        }
      });
      modal.present();
    })();
  }
  toggleGroup() {
    this.shownGroup = !this.shownGroup;
    console.log("Grupo", this.shownGroup);
  }
  openPage(page) {
    var _this9 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      if (page == "sesion") {
        _this9.modalSheet = true;
        _this9.banderaSesion = true;
        yield _this9.drawComponent();
      } else if (page == "delete") _this9.deleteAccount();else if (page == "nipchange") _this9.cambiarNip();else {
        _this9.shownGroup = null;
        _this9.menuCtrl.close();
        _this9.navCtrl.navigateRoot(page);
      }
    })();
  }
  cambiarNip() {
    var _this0 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const alert = yield _this0.alertCtrl.create({
        header: "Cuidado",
        message: "¿Estas seguro de cambiar tu NIP?",
        inputs: [{
          name: "nip",
          placeholder: "Ingrese NIP actual:",
          type: "tel"
        }],
        buttons: ['Cancelar', {
          text: "Cambiar",
          handler: function () {
            var _ref5 = (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (data) {
              _this0.nip = yield _this0.storage.get('nipc');
              if (ts_md5__WEBPACK_IMPORTED_MODULE_4__.Md5.hashStr(data.nip) == _this0.nip) {
                const nipActual = _this0.nip; // hash del NIP vigente: lo necesita cambioNip para validar la sesión
                yield _this0.storage.remove('nipc');
                _this0.menuCtrl.close();
                _this0.utilsProvider.mensajeAlert("Validación", "Correcta : Cambiando NIP");
                _this0.navCtrl.navigateRoot("/nip", {
                  queryParams: {
                    modo: 'cambio',
                    nipActual
                  }
                });
              } else {
                _this0.utilsProvider.mensajeAlert("NIP Incorrecto", "Intente Nuevamente, por favor.");
              }
            });
            return function handler(_x3) {
              return _ref5.apply(this, arguments);
            };
          }()
        }]
      });
      alert.present();
    })();
  }
  cambiarBanderaPreferencia() {
    this.modalSheet = !this.modalSheet;
    if (this.banderaSesion) this.banderaSesion = false;
  }
  drawComponent() {
    var _this1 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const timeses = yield _this1.storage.get('session_config');
      _this1.sestimemod = timeses || 900000;
    })();
  }
  changeSessionTime(e) {
    this.sestimemod = e.detail.value;
  }
  savePrefe() {
    var _this10 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      _this10.modalSheet = false;
      _this10.presentToast1();
      console.log("Respuesta de tiempo", _this10.sestimemod);
      _this10.sestimemod === 900000 ? yield _this10.changesessiontimeDefault() : yield _this10.changesessiontimeAdd();
      _this10.shownGroup = null;
      _this10.menuCtrl.close();
      _this10.navCtrl.navigateRoot("/inicio");
    })();
  }
  changesessiontimeDefault() {
    var _this11 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      yield _this11.storage.remove('session_config');
      const time_init = Date.now();
      const sessiontime = time_init + 900;
      yield _this11.storage.set('session_limit', sessiontime);
    })();
  }
  changesessiontimeAdd() {
    var _this12 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      yield _this12.storage.set('session_config', _this12.sestimemod);
      const time_init = Date.now();
      const sessiontime = time_init + _this12.sestimemod;
      yield _this12.storage.set('session_limit', sessiontime);
      console.log("Nuevo tiempo agregado", sessiontime);
    })();
  }
  dismissdragger() {
    this.modalSheet = false;
    this.modalCtrl.dismiss({
      dismissed: true
    });
    //   this.drawerState = DrawerState.Bottom;
  }
  presentToast1() {
    var _this13 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const toast = yield _this13.toastController.create({
        message: "Se guardaron sus preferencias correctamente.",
        duration: 3000
      });
      toast.present();
    })();
  }
  closemenu() {
    this.menuCtrl.close();
  }
}
_AppComponent = AppComponent;
_AppComponent.ɵfac = function AppComponent_Factory(t) {
  return new (t || _AppComponent)(_angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵdirectiveInject"](_ionic_storage_angular__WEBPACK_IMPORTED_MODULE_18__.Storage), _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_19__.Platform), _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_20__.MenuController), _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_20__.AlertController), _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_20__.ModalController), _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵdirectiveInject"](src_app_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_9__.AuthService), _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_20__.ToastController), _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_19__.NavController), _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵdirectiveInject"](_services_auth_service_events_service__WEBPACK_IMPORTED_MODULE_10__.EventsService), _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵdirectiveInject"](_ngx_translate_core__WEBPACK_IMPORTED_MODULE_21__.TranslateService), _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵdirectiveInject"](_services_utils_common_utils__WEBPACK_IMPORTED_MODULE_11__.commonUtilsProvider), _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_20__.LoadingController), _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵdirectiveInject"](_services_crashlytics_crashlytics_service__WEBPACK_IMPORTED_MODULE_12__.CrashlyticsService), _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵdirectiveInject"](_services_push_push_service__WEBPACK_IMPORTED_MODULE_13__.PushService), _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵdirectiveInject"](_services_app_check_app_check_service__WEBPACK_IMPORTED_MODULE_14__.AppCheckService), _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵdirectiveInject"](_services_ui_zona_segura_service__WEBPACK_IMPORTED_MODULE_15__.ZonaSeguraService));
};
_AppComponent.ɵcmp = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵdefineComponent"]({
  type: _AppComponent,
  selectors: [["app-root"]],
  viewQuery: function AppComponent_Query(rf, ctx) {
    if (rf & 1) {
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵviewQuery"](_ionic_angular__WEBPACK_IMPORTED_MODULE_20__.IonRouterOutlet, 7);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵviewQuery"](_c0, 5);
    }
    if (rf & 2) {
      let _t;
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵqueryRefresh"](_t = _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵloadQuery"]()) && (ctx.routerOutlet = _t.first);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵqueryRefresh"](_t = _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵloadQuery"]()) && (ctx.content = _t.first);
    }
  },
  decls: 47,
  vars: 33,
  consts: [["select2", ""], ["id", "content", "swipeBackEnabled", "true"], ["contentId", "content", "id", "main-menu", 3, "ngClass"], [1, "nobg", "text-white", "pt-3"], ["button", "true", "detail", "false", "lines", "none", 1, "nobg", "text-white", "items", 3, "click"], ["name", "document-text-outline"], ["text-left", "", "text-nowrap", ""], ["button", "true", "detail", "false", "class", "nobg text-white items", "lines", "none", 3, "click", 4, "ngIf"], ["button", "true", "detail", "false", "lines", "none", "text-wrap", "", 1, "nobg", "text-white", "items", 3, "click", "ngClass"], ["name", "options-outline"], [1, "mleft", 3, "name"], ["class", "submenu text-white", 4, "ngIf"], ["name", "information-circle-outline"], ["role", "separator", "aria-hidden", "true", 1, "u-menu-divider"], ["name", "people-circle-outline"], ["name", "log-out-outline"], ["lines", "none", 1, "nobg", "text-white", "pt-2"], [1, "small", "ion-text-center"], [3, "didDismiss", "isOpen", "breakpoints", "initialBreakpoint"], ["name", "business-outline"], ["text-nowrap", ""], [2, "padding", "3px", "font-size", "small", 3, "ngClass"], ["name", "people-outline"], ["name", "timer-outline"], [1, "submenu", "text-white"], ["button", "true", "detail", "false", "class", "nobg text-white subitem", "lines", "none", 3, "click", 4, "ngFor", "ngForOf"], ["button", "true", "detail", "false", "lines", "none", 1, "nobg", "text-white", "subitem", 3, "click"], ["text-left", "", "text-nowrap", "", 1, "pd0"], ["name", "person-add-outline"], [1, "drawer-content", "dragstyles", "pt-2"], ["color", "light", "aria-label", "Cerrar", 1, "btn-dismiss", "float-right", 3, "click"], ["name", "close"], ["text-center", "", 4, "ngIf"], [4, "ngIf"], [1, "ion-text-center"], ["size", "large", "type", "button", 1, "btn", 2, "display", "block", "margin-left", "auto !important", "margin-right", "auto !important", "width", "90%", 3, "click"], ["text-center", ""], [1, "my-2", "u-text-base-dark"], [1, "preferencescls", "nobg", "u-w-full"], ["interface", "popover", 1, "ion-text-center", "expand-select", "inputs", "u-align-center", 3, "ionChange", "value"], ["text-wrap", "", 3, "value"], [3, "value"]],
  template: function AppComponent_Template(rf, ctx) {
    if (rf & 1) {
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](0, "ion-app");
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelement"](1, "ion-router-outlet", 1);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](2, "ion-menu", 2)(3, "ion-content", 3)(4, "ion-item", 4);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵlistener"]("click", function AppComponent_Template_ion_item_click_4_listener() {
        return ctx.goToPageByName("perfil");
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelement"](5, "ion-icon", 5);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](6, "p", 6);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtext"](7);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵpipe"](8, "translate");
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementContainerStart"](9);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtemplate"](10, AppComponent_ion_item_10_Template, 7, 8, "ion-item", 7);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementContainerEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtemplate"](11, AppComponent_ion_item_11_Template, 5, 3, "ion-item", 7)(12, AppComponent_ion_item_12_Template, 5, 3, "ion-item", 7);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](13, "ion-item", 8);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵlistener"]("click", function AppComponent_Template_ion_item_click_13_listener() {
        return ctx.toggleGroup();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelement"](14, "ion-icon", 9);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](15, "p", 6);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtext"](16);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵpipe"](17, "translate");
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelement"](18, "ion-icon", 10);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtemplate"](19, AppComponent_ion_list_19_Template, 2, 1, "ion-list", 11)(20, AppComponent_ion_item_20_Template, 5, 3, "ion-item", 7);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](21, "ion-item", 4);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵlistener"]("click", function AppComponent_Template_ion_item_click_21_listener() {
        return ctx.goToPageByName("help");
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelement"](22, "ion-icon", 12);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](23, "p", 6);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtext"](24);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵpipe"](25, "translate");
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](26, "ion-item", 4);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵlistener"]("click", function AppComponent_Template_ion_item_click_26_listener() {
        return ctx.goToPageByName("terminos");
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelement"](27, "ion-icon", 5);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](28, "p", 6);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtext"](29);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵpipe"](30, "translate");
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelement"](31, "div", 13);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](32, "ion-item", 4);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵlistener"]("click", function AppComponent_Template_ion_item_click_32_listener() {
        return ctx.cambiarCuenta();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelement"](33, "ion-icon", 14);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](34, "p", 6);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtext"](35);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵpipe"](36, "translate");
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](37, "ion-item", 4);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵlistener"]("click", function AppComponent_Template_ion_item_click_37_listener() {
        return ctx.cerrarSession();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelement"](38, "ion-icon", 15);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](39, "p", 6);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtext"](40);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵpipe"](41, "translate");
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementEnd"]()();
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](42, "ion-item", 16)(43, "p", 17);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtext"](44);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementEnd"]()()();
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementStart"](45, "ion-modal", 18);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵlistener"]("didDismiss", function AppComponent_Template_ion_modal_didDismiss_45_listener() {
        return ctx.modalSheet = false;
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtemplate"](46, AppComponent_ng_template_46_Template, 10, 2, "ng-template");
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵelementEnd"]()()();
    }
    if (rf & 2) {
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵproperty"]("ngClass", "menu-o menu-" + ctx.application);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtextInterpolate"](_angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵpipeBind1"](8, 18, "MENU.PROFILE"));
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"](3);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵproperty"]("ngIf", ctx.tipoUsuario == 1);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵproperty"]("ngIf", ctx.distribuidor == "2" && ctx.application != "pagolatino");
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵproperty"]("ngIf", ctx.application != "pagolatino");
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵproperty"]("ngClass", _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵpureFunction1"](30, _c1, ctx.shownGroup));
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"](3);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtextInterpolate"](_angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵpipeBind1"](17, 20, "MENU.CONFIG.TITLE"));
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"](2);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵproperty"]("name", ctx.shownGroup ? "chevron-up-outline" : "chevron-forward-outline");
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵproperty"]("ngIf", ctx.shownGroup);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵproperty"]("ngIf", ctx.application != "pagolatino");
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"](4);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtextInterpolate"](_angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵpipeBind1"](25, 22, "MENU.HELP"));
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtextInterpolate"](_angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵpipeBind1"](30, 24, "MENU.TERMS"));
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"](6);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtextInterpolate"](_angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵpipeBind1"](36, 26, "MENU.CHANGE_ACCOUNT"));
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"](5);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtextInterpolate"](_angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵpipeBind1"](41, 28, "MENU.LOGOUT"));
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"](4);
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵtextInterpolate1"]("v", ctx.currentversion, "");
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵproperty"]("isOpen", ctx.modalSheet)("breakpoints", _angular_core__WEBPACK_IMPORTED_MODULE_16__["ɵɵpureFunction0"](32, _c2))("initialBreakpoint", 0.5);
    }
  },
  dependencies: [_angular_common__WEBPACK_IMPORTED_MODULE_22__.NgClass, _angular_common__WEBPACK_IMPORTED_MODULE_22__.NgForOf, _angular_common__WEBPACK_IMPORTED_MODULE_22__.NgIf, _ionic_angular__WEBPACK_IMPORTED_MODULE_20__.IonApp, _ionic_angular__WEBPACK_IMPORTED_MODULE_20__.IonButton, _ionic_angular__WEBPACK_IMPORTED_MODULE_20__.IonCard, _ionic_angular__WEBPACK_IMPORTED_MODULE_20__.IonContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_20__.IonIcon, _ionic_angular__WEBPACK_IMPORTED_MODULE_20__.IonItem, _ionic_angular__WEBPACK_IMPORTED_MODULE_20__.IonLabel, _ionic_angular__WEBPACK_IMPORTED_MODULE_20__.IonList, _ionic_angular__WEBPACK_IMPORTED_MODULE_20__.IonMenu, _ionic_angular__WEBPACK_IMPORTED_MODULE_20__.IonSelect, _ionic_angular__WEBPACK_IMPORTED_MODULE_20__.IonSelectOption, _ionic_angular__WEBPACK_IMPORTED_MODULE_20__.IonModal, _ionic_angular__WEBPACK_IMPORTED_MODULE_20__.SelectValueAccessor, _ionic_angular__WEBPACK_IMPORTED_MODULE_20__.IonRouterOutlet, _ngx_translate_core__WEBPACK_IMPORTED_MODULE_21__.TranslatePipe],
  styles: ["\n\nion-icon[_ngcontent-%COMP%] {\n  \n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n}\nion-icon[class*=custom-][_ngcontent-%COMP%] {\n  -webkit-mask-size: contain;\n          mask-size: contain;\n  -webkit-mask-position: 50% 50%;\n          mask-position: 50% 50%;\n  -webkit-mask-repeat: no-repeat;\n          mask-repeat: no-repeat;\n  background: currentColor;\n  width: 1em;\n  height: 1em;\n}\nion-icon[class*=custom-facebook][_ngcontent-%COMP%] {\n  -webkit-mask-image: url('facebook.svg');\n          mask-image: url('facebook.svg');\n}\nion-icon[class*=custom-instagram][_ngcontent-%COMP%] {\n  -webkit-mask-image: url('instagram.svg');\n          mask-image: url('instagram.svg');\n}\nion-icon[class*=custom-twitter][_ngcontent-%COMP%] {\n  -webkit-mask-image: url('twitter.svg');\n          mask-image: url('twitter.svg');\n}\nion-icon[class*=custom-youtube][_ngcontent-%COMP%] {\n  -webkit-mask-image: url('youtube.svg');\n          mask-image: url('youtube.svg');\n}\nion-icon[class*=custom-pinterest][_ngcontent-%COMP%] {\n  -webkit-mask-image: url('pinterest.svg');\n          mask-image: url('pinterest.svg');\n}\nion-icon[class*=custom-share][_ngcontent-%COMP%] {\n  -webkit-mask-image: url('compartir.svg');\n          mask-image: url('compartir.svg');\n}\n\n\n\n.menu-logout[_ngcontent-%COMP%]   p[_ngcontent-%COMP%] {\n  color: #ff6b6b !important;\n  font-weight: 600;\n}\n/*# sourceMappingURL=data:application/json;charset=utf-8;base64,eyJ2ZXJzaW9uIjozLCJzb3VyY2VzIjpbIndlYnBhY2s6Ly8uL3NyYy9hcHAvYXBwLmNvbXBvbmVudC5zY3NzIl0sIm5hbWVzIjpbXSwibWFwcGluZ3MiOiJBQUFBLGNBQUE7QUFDQTtFQTJCRTs7Ozs7Ozs7Ozs7Ozs7R0FBQTtBQVhGO0FBZkU7RUFDRSwwQkFBQTtVQUFBLGtCQUFBO0VBQ0EsOEJBQUE7VUFBQSxzQkFBQTtFQUNBLDhCQUFBO1VBQUEsc0JBQUE7RUFDQSx3QkFBQTtFQUNBLFVBQUE7RUFDQSxXQUFBO0FBaUJKO0FBZkU7RUFDRSx1Q0FBQTtVQUFBLCtCQUFBO0FBaUJKO0FBZkU7RUFDRSx3Q0FBQTtVQUFBLGdDQUFBO0FBaUJKO0FBZkU7RUFDRSxzQ0FBQTtVQUFBLDhCQUFBO0FBaUJKO0FBZkU7RUFDRSxzQ0FBQTtVQUFBLDhCQUFBO0FBaUJKO0FBZkU7RUFDRSx3Q0FBQTtVQUFBLGdDQUFBO0FBaUJKO0FBZkU7RUFDRSx3Q0FBQTtVQUFBLGdDQUFBO0FBaUJKOztBQUNBLDhFQUFBO0FBQ0E7RUFDRSx5QkFBQTtFQUNBLGdCQUFBO0FBRUYiLCJzb3VyY2VzQ29udGVudCI6WyIvKkN1c3RvbSBpY29uKi9cbmlvbi1pY29uIHtcbiAgJltjbGFzcyo9XCJjdXN0b20tXCJdIHtcbiAgICBtYXNrLXNpemU6IGNvbnRhaW47XG4gICAgbWFzay1wb3NpdGlvbjogNTAlIDUwJTtcbiAgICBtYXNrLXJlcGVhdDogbm8tcmVwZWF0O1xuICAgIGJhY2tncm91bmQ6IGN1cnJlbnRDb2xvcjtcbiAgICB3aWR0aDogMWVtO1xuICAgIGhlaWdodDogMWVtO1xuICB9XG4gICZbY2xhc3MqPVwiY3VzdG9tLWZhY2Vib29rXCJdIHtcbiAgICBtYXNrLWltYWdlOiB1cmwoJy4uL2Fzc2V0cy9pY29uL2ZhY2Vib29rLnN2ZycpO1xuICB9XG4gICZbY2xhc3MqPVwiY3VzdG9tLWluc3RhZ3JhbVwiXSB7XG4gICAgbWFzay1pbWFnZTogdXJsKCcuLi9hc3NldHMvaWNvbi9pbnN0YWdyYW0uc3ZnJyk7XG4gIH1cbiAgJltjbGFzcyo9XCJjdXN0b20tdHdpdHRlclwiXSB7XG4gICAgbWFzay1pbWFnZTogdXJsKCcuLi9hc3NldHMvaWNvbi90d2l0dGVyLnN2ZycpO1xuICB9XG4gICZbY2xhc3MqPVwiY3VzdG9tLXlvdXR1YmVcIl0ge1xuICAgIG1hc2staW1hZ2U6IHVybCgnLi4vYXNzZXRzL2ljb24veW91dHViZS5zdmcnKTtcbiAgfVxuICAmW2NsYXNzKj1cImN1c3RvbS1waW50ZXJlc3RcIl0ge1xuICAgIG1hc2staW1hZ2U6IHVybCgnLi4vYXNzZXRzL2ljb24vcGludGVyZXN0LnN2ZycpO1xuICB9XG4gICZbY2xhc3MqPVwiY3VzdG9tLXNoYXJlXCJdIHtcbiAgICBtYXNrLWltYWdlOiB1cmwoJy4uL2Fzc2V0cy9pY29uL2NvbXBhcnRpci5zdmcnKTtcbiAgfVxuICAvKlxuICAmW2NsYXNzKj1cImN1c3RvbS1iYWdcIl0ge1xuICAgIG1hc2staW1hZ2U6IHVybCgnLi4vYXNzZXRzL2ljb24vYmFnLnN2ZycpO1xuICB9XG4gICZbY2xhc3MqPVwiY3VzdG9tLXN1cHBvcnRcIl0ge1xuICAgIG1hc2staW1hZ2U6IHVybCgnLi4vYXNzZXRzL2ljb24vb25saW5lLXN1cHBvcnQuc3ZnJyk7XG4gIH1cbiAgJltjbGFzcyo9XCJzZWxscG9pbnRcIl0ge1xuICAgIG1hc2staW1hZ2U6IHVybCgnLi4vYXNzZXRzL2ljb24vc2VsbHBvaW50LnBuZycpO1xuICB9XG4gICZbY2xhc3MqPVwiY3VzdG9tLWN1cG9uXCJdIHtcbiAgICBtYXNrLWltYWdlOiB1cmwoJy4uL2Fzc2V0cy9pY29uL2N1cG9uLnN2ZycpO1xuICAgIHRyYW5zZm9ybTogcm90YXRlKDE4MGRlZyk7XG4gIH1cbiAgKi9cbn1cbi8qIENlcnJhciBzZXNpb246IGFjY2lvbiBkZXN0cnVjdGl2YSwgdGV4dG8gcmVzYWx0YWRvIGVuIHJvam8gKGF1ZGl0b3JpYSBVWCkgKi9cbi5tZW51LWxvZ291dCBwIHtcbiAgY29sb3I6ICNmZjZiNmIgIWltcG9ydGFudDtcbiAgZm9udC13ZWlnaHQ6IDYwMDtcbn1cbiJdLCJzb3VyY2VSb290IjoiIn0= */"]
});

/***/ }),

/***/ 50635:
/*!*******************************!*\
  !*** ./src/app/app.module.ts ***!
  \*******************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

"use strict";
__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   AppModule: () => (/* binding */ AppModule),
/* harmony export */   createTranslateLoader: () => (/* binding */ createTranslateLoader)
/* harmony export */ });
/* harmony import */ var _angular_platform_browser__WEBPACK_IMPORTED_MODULE_14__ = __webpack_require__(/*! @angular/platform-browser */ 80436);
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_11__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_10__ = __webpack_require__(/*! @ionic/angular */ 37401);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_12__ = __webpack_require__(/*! @ionic/angular */ 78205);
/* harmony import */ var _app_component__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./app.component */ 20092);
/* harmony import */ var _app_routing_module__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ./app-routing.module */ 94114);
/* harmony import */ var _angular_common_http__WEBPACK_IMPORTED_MODULE_13__ = __webpack_require__(/*! @angular/common/http */ 46443);
/* harmony import */ var _services_api_api_interceptor__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ./services/api/api.interceptor */ 87385);
/* harmony import */ var _ionic_storage_angular__WEBPACK_IMPORTED_MODULE_16__ = __webpack_require__(/*! @ionic/storage-angular */ 26817);
/* harmony import */ var _ionic_storage__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @ionic/storage */ 60850);
/* harmony import */ var _awesome_cordova_plugins_in_app_browser_ngx__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! @awesome-cordova-plugins/in-app-browser/ngx */ 80197);
/* harmony import */ var _services_utils_menu__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! ./services/utils/menu */ 13562);
/* harmony import */ var _ngx_translate_core__WEBPACK_IMPORTED_MODULE_15__ = __webpack_require__(/*! @ngx-translate/core */ 90852);
/* harmony import */ var _ngx_translate_http_loader__WEBPACK_IMPORTED_MODULE_8__ = __webpack_require__(/*! @ngx-translate/http-loader */ 18952);
/* harmony import */ var _services_utils_common_utils__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! ./services/utils/common-utils */ 31860);
/* harmony import */ var swiper_element_bundle__WEBPACK_IMPORTED_MODULE_7__ = __webpack_require__(/*! swiper/element/bundle */ 10493);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_9__ = __webpack_require__(/*! @angular/core */ 37580);
var _AppModule;














//import { NgHcaptchaModule } from 'ng-hcaptcha';





(0,swiper_element_bundle__WEBPACK_IMPORTED_MODULE_7__.register)();
function createTranslateLoader(http) {
  return new _ngx_translate_http_loader__WEBPACK_IMPORTED_MODULE_8__.TranslateHttpLoader(http, "./assets/i18n/", ".json");
}
class AppModule {}
_AppModule = AppModule;
_AppModule.ɵfac = function AppModule_Factory(t) {
  return new (t || _AppModule)();
};
_AppModule.ɵmod = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵdefineNgModule"]({
  type: _AppModule,
  bootstrap: [_app_component__WEBPACK_IMPORTED_MODULE_0__.AppComponent]
});
_AppModule.ɵinj = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵdefineInjector"]({
  providers: [_awesome_cordova_plugins_in_app_browser_ngx__WEBPACK_IMPORTED_MODULE_4__.InAppBrowser, _services_utils_menu__WEBPACK_IMPORTED_MODULE_5__.MenuProvider, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonDatetime, _services_utils_common_utils__WEBPACK_IMPORTED_MODULE_6__.commonUtilsProvider, {
    provide: _angular_router__WEBPACK_IMPORTED_MODULE_11__.RouteReuseStrategy,
    useClass: _ionic_angular__WEBPACK_IMPORTED_MODULE_12__.IonicRouteStrategy
  }, {
    provide: _angular_common_http__WEBPACK_IMPORTED_MODULE_13__.HTTP_INTERCEPTORS,
    useClass: _services_api_api_interceptor__WEBPACK_IMPORTED_MODULE_2__.ApiInterceptor,
    multi: true
  }
  // { provide: RECAPTCHA_V3_SITE_KEY, useValue: ENV.RECAPTCHA.key }
  ],
  imports: [_angular_platform_browser__WEBPACK_IMPORTED_MODULE_14__.BrowserModule, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonicModule.forRoot({
    mode: 'ios',
    rippleEffect: false
  }), _ngx_translate_core__WEBPACK_IMPORTED_MODULE_15__.TranslateModule.forRoot({
    defaultLanguage: 'es',
    loader: {
      provide: _ngx_translate_core__WEBPACK_IMPORTED_MODULE_15__.TranslateLoader,
      useFactory: createTranslateLoader,
      deps: [_angular_common_http__WEBPACK_IMPORTED_MODULE_13__.HttpClient]
    }
  }), _app_routing_module__WEBPACK_IMPORTED_MODULE_1__.AppRoutingModule, _angular_common_http__WEBPACK_IMPORTED_MODULE_13__.HttpClientModule, _ionic_storage_angular__WEBPACK_IMPORTED_MODULE_16__.IonicStorageModule.forRoot({
    name: 'dg_tae',
    driverOrder: [_ionic_storage__WEBPACK_IMPORTED_MODULE_3__.Drivers.IndexedDB, _ionic_storage__WEBPACK_IMPORTED_MODULE_3__.Drivers.LocalStorage]
  })]
});
(function () {
  (typeof ngJitMode === "undefined" || ngJitMode) && _angular_core__WEBPACK_IMPORTED_MODULE_9__["ɵɵsetNgModuleScope"](AppModule, {
    declarations: [_app_component__WEBPACK_IMPORTED_MODULE_0__.AppComponent],
    imports: [_angular_platform_browser__WEBPACK_IMPORTED_MODULE_14__.BrowserModule, _ionic_angular__WEBPACK_IMPORTED_MODULE_10__.IonicModule, _ngx_translate_core__WEBPACK_IMPORTED_MODULE_15__.TranslateModule, _app_routing_module__WEBPACK_IMPORTED_MODULE_1__.AppRoutingModule, _angular_common_http__WEBPACK_IMPORTED_MODULE_13__.HttpClientModule, _ionic_storage_angular__WEBPACK_IMPORTED_MODULE_16__.IonicStorageModule]
  });
})();

/***/ }),

/***/ 63073:
/*!********************************************************************************!*\
  !*** ./src/app/pages/notification/notification-push/notification-push.page.ts ***!
  \********************************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

"use strict";
__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   NotificationPushPage: () => (/* binding */ NotificationPushPage)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var _environments_environment__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ../../../../environments/environment */ 45312);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! @ionic/angular */ 78205);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! @ionic/angular */ 37401);
/* harmony import */ var src_app_services_api_api_service__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! src/app/services/api/api.service */ 46929);
/* harmony import */ var _angular_common__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! @angular/common */ 60316);

var _NotificationPushPage;





function NotificationPushPage_div_14_Template(rf, ctx) {
  if (rf & 1) {
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementStart"](0, "div", 11);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelement"](1, "img", 12);
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementEnd"]();
  }
  if (rf & 2) {
    const ctx_r0 = _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵnextContext"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵadvance"]();
    _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵpropertyInterpolate"]("src", ctx_r0.imagenURL, _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵsanitizeUrl"]);
  }
}
class NotificationPushPage {
  constructor(navParams, modalCtrl, api) {
    this.navParams = navParams;
    this.modalCtrl = modalCtrl;
    this.api = api;
    this.imagenURL = '';
    this.application = _environments_environment__WEBPACK_IMPORTED_MODULE_1__.environment.APPLICATION;
    this.logo = 'assets/icon/' + this.application + '_icon.png';
    this.token = this.navParams.get('token');
    this.title = this.navParams.get('title');
    this.description = this.navParams.get('description');
    this.fecha = this.navParams.get('fecha');
    this.leido = this.navParams.get('leido');
    this.tipo = this.navParams.get('tipo');
    this.imagenURL = this.navParams.get('imagenURL');
    console.log('Datos de Notificacion YYY');
    if (this.tipo == 'privado' && this.leido == 0) {
      this.leerNotificacion(this.token);
    }
  }
  ionViewWillLoad() {
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {})();
  }
  dismiss() {
    this.modalCtrl.dismiss({
      'dismissed': true
    });
  }
  leerNotificacion(token) {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      console.log('ID de Notificacion', token);
      // fire-and-forget: sin loading ni alerta (marca la notificación como leída)
      yield _this.api.call('leerNotificacion', {
        notifyID: token
      }, {
        autoAlertOnFail: false
      });
    })();
  }
}
_NotificationPushPage = NotificationPushPage;
_NotificationPushPage.ɵfac = function NotificationPushPage_Factory(t) {
  return new (t || _NotificationPushPage)(_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_4__.NavParams), _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdirectiveInject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_5__.ModalController), _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdirectiveInject"](src_app_services_api_api_service__WEBPACK_IMPORTED_MODULE_2__.ApiService));
};
_NotificationPushPage.ɵcmp = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdefineComponent"]({
  type: _NotificationPushPage,
  selectors: [["app-notification-push"]],
  decls: 15,
  vars: 5,
  consts: [[1, "modal_content", "ion-text-center"], ["padding-top", "", 1, "infobox", "infobox-center"], ["aria-label", "Cerrar", 1, "btn-close", 3, "click"], ["name", "close"], [1, "icon-wrap", "icon-sm", "rounded-50", "bg-white"], ["alt", "Logo", 3, "src"], [1, "pt-3", "ion-text-center"], [1, "title", "text-color-theme"], [1, "text-muted", "small", 3, "innerHTML"], [2, "font-size", "0.9rem", 3, "innerHTML"], ["class", "vertical-align-content ion-text-center", 4, "ngIf"], [1, "vertical-align-content", "ion-text-center"], ["alt", "Banner", 3, "src"]],
  template: function NotificationPushPage_Template(rf, ctx) {
    if (rf & 1) {
      _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementStart"](0, "ion-header");
      _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelement"](1, "p");
      _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementStart"](2, "ion-content")(3, "div", 0)(4, "figure", 1)(5, "button", 2);
      _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵlistener"]("click", function NotificationPushPage_Template_button_click_5_listener() {
        return ctx.dismiss();
      });
      _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelement"](6, "ion-icon", 3);
      _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementStart"](7, "span", 4);
      _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelement"](8, "img", 5);
      _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementStart"](9, "figcaption", 6)(10, "h5", 7);
      _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵtext"](11);
      _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelement"](12, "p", 8)(13, "p", 9);
      _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementEnd"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵtemplate"](14, NotificationPushPage_div_14_Template, 2, 1, "div", 10);
      _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵelementEnd"]()()();
    }
    if (rf & 2) {
      _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵadvance"](8);
      _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵpropertyInterpolate"]("src", ctx.logo, _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵsanitizeUrl"]);
      _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵadvance"](3);
      _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵtextInterpolate"](ctx.title);
      _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵproperty"]("innerHTML", ctx.fecha, _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵsanitizeHtml"]);
      _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵproperty"]("innerHTML", ctx.description, _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵsanitizeHtml"]);
      _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵadvance"]();
      _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵproperty"]("ngIf", ctx.imagenURL);
    }
  },
  dependencies: [_angular_common__WEBPACK_IMPORTED_MODULE_6__.NgIf, _ionic_angular__WEBPACK_IMPORTED_MODULE_5__.IonContent, _ionic_angular__WEBPACK_IMPORTED_MODULE_5__.IonHeader, _ionic_angular__WEBPACK_IMPORTED_MODULE_5__.IonIcon],
  styles: ["/*# sourceMappingURL=data:application/json;charset=utf-8;base64,eyJ2ZXJzaW9uIjozLCJzb3VyY2VzIjpbXSwibmFtZXMiOltdLCJtYXBwaW5ncyI6IiIsInNvdXJjZVJvb3QiOiIifQ== */"]
});

/***/ }),

/***/ 87385:
/*!*************************************************!*\
  !*** ./src/app/services/api/api.interceptor.ts ***!
  \*************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

"use strict";
__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   ApiInterceptor: () => (/* binding */ ApiInterceptor)
/* harmony export */ });
/* harmony import */ var rxjs__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! rxjs */ 95429);
/* harmony import */ var rxjs__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! rxjs */ 59452);
/* harmony import */ var rxjs_operators__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! rxjs/operators */ 36647);
/* harmony import */ var src_environments_environment__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! src/environments/environment */ 45312);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _app_check_app_check_service__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ../app-check/app-check.service */ 80041);
var _ApiInterceptor;





class ApiInterceptor {
  constructor(appCheck) {
    this.appCheck = appCheck;
    this.credencial = /^[A-Za-z0-9]+$/;
    this.conAppCheck = {
      registro: {
        nuevo: true,
        espera: 10000
      },
      login: {
        nuevo: false,
        espera: 5000
      },
      forgotPassword: {
        nuevo: false,
        espera: 5000
      }
    };
  }
  intercept(req, next) {
    if (req.method !== 'POST' || typeof req.body !== 'string') return next.handle(req);
    const base = src_environments_environment__WEBPACK_IMPORTED_MODULE_0__.environment.API_URL;
    const api = this.empiezaCon(req.url, base);
    const apiNueva = this.empiezaCon(req.url, src_environments_environment__WEBPACK_IMPORTED_MODULE_0__.environment.API_NEW_URL_);
    if (!api && !apiNueva) return next.handle(req);
    const peticion = api ? this.conBearer(req) : req;
    const opciones = api ? this.opcionesAppCheck(req.url.substring(base.length)) : null;
    const token$ = opciones && this.appCheck.activo ? (0,rxjs__WEBPACK_IMPORTED_MODULE_2__.from)(this.appCheck.token(opciones.nuevo, opciones.espera)) : (0,rxjs__WEBPACK_IMPORTED_MODULE_3__.of)('');
    return token$.pipe((0,rxjs_operators__WEBPACK_IMPORTED_MODULE_4__.switchMap)(token => {
      const salida = token ? peticion.clone({
        body: `${peticion.body}&appcheck=${encodeURIComponent(token)}`
      }) : peticion;
      return next.handle(salida);
    }));
  }
  opcionesAppCheck(ruta) {
    const metodo = ruta.split(/[?#/]/)[0];
    return Object.prototype.hasOwnProperty.call(this.conAppCheck, metodo) ? this.conAppCheck[metodo] : null;
  }
  conBearer(req) {
    if (req.headers.has('Authorization')) return req;
    const pares = req.body.split('&');
    const keys = pares.filter(par => par.indexOf('key=') === 0);
    const nips = pares.filter(par => par.indexOf('nip=') === 0);
    if (keys.length !== 1 || nips.length !== 1) return req;
    const key = keys[0].substring(4);
    const nip = nips[0].substring(4);
    if (!this.credencial.test(key) || !this.credencial.test(nip)) return req;
    const cuerpo = pares.filter(par => par !== keys[0] && par !== nips[0]).join('&');
    return req.clone({
      body: cuerpo,
      setHeaders: {
        Authorization: `Bearer ${key}:${nip}`
      }
    });
  }
  empiezaCon(url, base) {
    return !!base && url.indexOf(base) === 0;
  }
}
_ApiInterceptor = ApiInterceptor;
_ApiInterceptor.ɵfac = function ApiInterceptor_Factory(t) {
  return new (t || _ApiInterceptor)(_angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵinject"](_app_check_app_check_service__WEBPACK_IMPORTED_MODULE_1__.AppCheckService));
};
_ApiInterceptor.ɵprov = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdefineInjectable"]({
  token: _ApiInterceptor,
  factory: _ApiInterceptor.ɵfac
});

/***/ }),

/***/ 46929:
/*!*********************************************!*\
  !*** ./src/app/services/api/api.service.ts ***!
  \*********************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

"use strict";
__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   ApiService: () => (/* binding */ ApiService)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _auth_service_auth_service__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ../auth-service/auth-service */ 74154);
/* harmony import */ var _session_session_service__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ../session/session.service */ 16893);
/* harmony import */ var _ui_ui_feedback_service__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! ../ui/ui-feedback.service */ 99733);
/* harmony import */ var _utils_logger_service__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! ../utils/logger.service */ 37760);

var _ApiService;





/**
 * ApiService — punto ÚNICO de llamadas al backend.
 *
 * Elimina el andamiaje duplicado (loading + try/catch + postData + alert) que hoy
 * se reimplementa a mano en ~52 de 79 pages. Centraliza: credenciales de sesión,
 * loading, manejo de error y alerta. Reusa AuthService para el transporte (que ya
 * adjunta los metadatos de dispositivo vAPP/nAPP/osAPP/...).
 *
 * Migración de una page típica:
 *   // ANTES (~20 líneas por llamada):
 *   const loading = await this.loadingCtrl.create({message:'Cargando...'});
 *   await loading.present();
 *   try {
 *     const key = await this.storage.get('key'); const nip = await this.storage.get('nipc');
 *     const r: any = await this.auth.postData(`key=${key}&nip=${nip}&x=${x}`, 'endpoint');
 *     loading.dismiss();
 *     if (r.success === false) { this.commonUtils.mensajeAlert(r.message); return; }
 *     ...usar r...
 *   } catch (e) { loading.dismiss(); this.commonUtils.mensajeAlert('Error'); }
 *
 *   // DESPUÉS (1 línea):
 *   const r = await this.api.call('endpoint', { x }, { loadingText: 'Cargando...' });
 *   if (r) { ...usar r... }   // null => ya se mostró el error
 */
class ApiService {
  constructor(auth, session, ui, log) {
    this.auth = auth;
    this.session = session;
    this.ui = ui;
    this.log = log;
  }
  /**
   * Llama un endpoint con manejo central de sesión/loading/error.
   * @returns la respuesta del backend, o `null` si hubo error (ya alertado).
   */
  call(_x) {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (endpoint, params = {}, opts = {}) {
      const {
        loadingText,
        base = 'legacy',
        withSession = true,
        autoAlertOnFail = true
      } = opts;
      const credentials = withSession ? yield _this.session.credentials(params) : new URLSearchParams(params).toString();
      let loading;
      if (loadingText) {
        loading = yield _this.ui.showLoading(loadingText);
      }
      try {
        const res = base === 'new' ? yield _this.auth.postData2(credentials, endpoint) : yield _this.auth.postData(credentials, endpoint);
        if (loading) {
          yield _this.ui.dismissLoading(loading);
        }
        if (res && res.success === false) {
          if (autoAlertOnFail) {
            yield _this.ui.error(res.message || 'Ocurrió un error.');
          }
          return null;
        }
        return res;
      } catch (err) {
        if (loading) {
          yield _this.ui.dismissLoading(loading);
        }
        _this.log.error(`ApiService.call(${endpoint}) falló`, err);
        if (autoAlertOnFail) {
          const msg = err && err.message ? err.message : 'No se pudo conectar. Intenta de nuevo.';
          yield _this.ui.error(msg);
        }
        return null;
      }
    }).apply(this, arguments);
  }
}
_ApiService = ApiService;
_ApiService.ɵfac = function ApiService_Factory(t) {
  return new (t || _ApiService)(_angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵinject"](_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_1__.AuthService), _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵinject"](_session_session_service__WEBPACK_IMPORTED_MODULE_2__.SessionService), _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵinject"](_ui_ui_feedback_service__WEBPACK_IMPORTED_MODULE_3__.UiFeedbackService), _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵinject"](_utils_logger_service__WEBPACK_IMPORTED_MODULE_4__.LoggerService));
};
_ApiService.ɵprov = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdefineInjectable"]({
  token: _ApiService,
  factory: _ApiService.ɵfac,
  providedIn: 'root'
});

/***/ }),

/***/ 80041:
/*!*********************************************************!*\
  !*** ./src/app/services/app-check/app-check.service.ts ***!
  \*********************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

"use strict";
__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   AppCheckService: () => (/* binding */ AppCheckService)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var _capacitor_core__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @capacitor/core */ 14070);
/* harmony import */ var _capacitor_firebase_app_check__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @capacitor-firebase/app-check */ 43141);
/* harmony import */ var src_environments_environment__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! src/environments/environment */ 45312);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! @angular/core */ 37580);

var _AppCheckService;




class AppCheckService {
  constructor() {
    this.inicio = null;
  }
  get activo() {
    const config = src_environments_environment__WEBPACK_IMPORTED_MODULE_3__.environment.APP_CHECK;
    return !!(config && config.ACTIVO) && _capacitor_core__WEBPACK_IMPORTED_MODULE_1__.Capacitor.isNativePlatform();
  }
  iniciar() {
    if (!this.activo) return Promise.resolve(false);
    if (!this.inicio) {
      const config = src_environments_environment__WEBPACK_IMPORTED_MODULE_3__.environment.APP_CHECK;
      this.inicio = Promise.resolve().then(() => _capacitor_firebase_app_check__WEBPACK_IMPORTED_MODULE_2__.FirebaseAppCheck.initialize({
        debug: !!config.DEBUG,
        isTokenAutoRefreshEnabled: false
      })).then(() => true, () => {
        this.inicio = null;
        return false;
      });
    }
    return this.inicio;
  }
  token() {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (nuevo = false, esperaMaxima = 3000) {
      const plazo = {
        vencido: false
      };
      let reloj;
      const espera = new Promise(resolve => {
        reloj = setTimeout(() => {
          plazo.vencido = true;
          resolve('');
        }, esperaMaxima);
      });
      try {
        return yield Promise.race([_this.pedir(nuevo, plazo), espera]);
      } finally {
        if (reloj) clearTimeout(reloj);
      }
    }).apply(this, arguments);
  }
  pedir(nuevo, plazo) {
    var _this2 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      try {
        if (!(yield _this2.iniciar()) || plazo.vencido) return '';
        const resultado = yield _capacitor_firebase_app_check__WEBPACK_IMPORTED_MODULE_2__.FirebaseAppCheck.getToken({
          forceRefresh: nuevo
        });
        return resultado && typeof resultado.token === 'string' ? resultado.token : '';
      } catch {
        return '';
      }
    })();
  }
}
_AppCheckService = AppCheckService;
_AppCheckService.ɵfac = function AppCheckService_Factory(t) {
  return new (t || _AppCheckService)();
};
_AppCheckService.ɵprov = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵdefineInjectable"]({
  token: _AppCheckService,
  factory: _AppCheckService.ɵfac,
  providedIn: 'root'
});

/***/ }),

/***/ 74154:
/*!*******************************************************!*\
  !*** ./src/app/services/auth-service/auth-service.ts ***!
  \*******************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

"use strict";
__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   AuthService: () => (/* binding */ AuthService)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var rxjs_operators__WEBPACK_IMPORTED_MODULE_10__ = __webpack_require__(/*! rxjs/operators */ 72354);
/* harmony import */ var rxjs__WEBPACK_IMPORTED_MODULE_7__ = __webpack_require__(/*! rxjs */ 10819);
/* harmony import */ var rxjs__WEBPACK_IMPORTED_MODULE_9__ = __webpack_require__(/*! rxjs */ 56196);
/* harmony import */ var _environments_environment__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ../../../environments/environment */ 45312);
/* harmony import */ var _angular_common_http__WEBPACK_IMPORTED_MODULE_8__ = __webpack_require__(/*! @angular/common/http */ 46443);
/* harmony import */ var _capacitor_device__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @capacitor/device */ 67801);
/* harmony import */ var src_app_services_utils_StorageKeys__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! src/app/services/utils/StorageKeys */ 20548);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_11__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_12__ = __webpack_require__(/*! @ionic/angular */ 78205);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_13__ = __webpack_require__(/*! @ionic/angular */ 37401);
/* harmony import */ var _ionic_storage__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! @ionic/storage */ 60850);
/* harmony import */ var _utils_common_utils__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! ../utils/common-utils */ 31860);
/* harmony import */ var _biometric_biometric_service__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! ../biometric/biometric.service */ 15405);

var _AuthService;












const {
  API_URL: apiUrl,
  API_NEW_URL_: apiNew,
  APPLICATION: NameAPP,
  VERSION: vAPP
} = _environments_environment__WEBPACK_IMPORTED_MODULE_1__.environment;
let appOS = 'Web';
let osVersion;
let IMEI;
let model;
class AuthService {
  constructor(platform, httpClient, storage, loadingCtrl, navCtrl, toastController, commonUtils, alertCtrl, biometric) {
    this.platform = platform;
    this.httpClient = httpClient;
    this.storage = storage;
    this.loadingCtrl = loadingCtrl;
    this.navCtrl = navCtrl;
    this.toastController = toastController;
    this.commonUtils = commonUtils;
    this.alertCtrl = alertCtrl;
    this.biometric = biometric;
    this.tiempo_inicio = 0;
    this.totalEspera = 0;
    this.sesionIniciada$ = new rxjs__WEBPACK_IMPORTED_MODULE_7__.Subject();
  }
  alertError(_x) {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (error, ISstring = false) {
      // Dedup: la construccion del texto vive en un solo lugar (commonUtils.alertError).
      if (ISstring) {
        _this.commonUtils.mensajeAlert('Ups... ocurrió un error', error);
        return;
      }
      return _this.commonUtils.alertError(error);
    }).apply(this, arguments);
  }
  getDataDevice() {
    var _this2 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const info = yield _capacitor_device__WEBPACK_IMPORTED_MODULE_2__.Device.getInfo();
      const id = yield _capacitor_device__WEBPACK_IMPORTED_MODULE_2__.Device.getId();
      IMEI = id.identifier;
      model = info.model;
      osVersion = info.osVersion;
      if (_this2.platform.is('ios')) appOS = 'iOS';else if (_this2.platform.is('android')) appOS = 'Android';else if (_this2.platform.is('ipad')) appOS = 'iPad';else if (_this2.platform.is('iphone')) appOS = 'iPhone';else if (_this2.platform.is('mobile')) appOS = 'Mobile';else if (_this2.platform.is('hybrid')) appOS = 'Hybrid';else if (_this2.platform.is('desktop')) appOS = 'Desktop';
    })();
  }
  getNotify() {
    var _this3 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (refresh = false) {
      try {
        const [key, nip, tiempoApp, notificacionesAPP] = yield Promise.all([_this3.storage.get('key'), _this3.storage.get('nipc'), _this3.storage.get('notificacionesAPP_time'), _this3.storage.get('notificacionesAPP')]);
        const time_init = Date.now();
        if (tiempoApp && tiempoApp < time_init || !tiempoApp || refresh) {
          console.log(`Eliminando notificacionesAPP: ${time_init}`);
          yield _this3.storage.remove('notificacionesAPP');
        } else if (notificacionesAPP) {
          console.log('Datos de notificacionesAPP obtenidos desde el Storage');
          return notificacionesAPP;
        }
        const res = yield _this3.postDataLoading(`key=${key}&nip=${nip}`, 'getNotificaciones');
        console.log('res getNotify', res);
        if (res.notificaciones) {
          const listNotificaciones = res.notificaciones;
          yield Promise.all([_this3.storage.set('notificacionesAPP', listNotificaciones), _this3.storage.set('notificacionesAPP_time', time_init + 1000 * 60 * 5)]);
          return listNotificaciones;
        }
      } catch (error) {
        console.error('Error en service getNotify', error);
        throw error;
      }
    }).apply(this, arguments);
  }
  getInfoApp() {
    var _this4 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      let [last_time, infoPublicApp] = yield Promise.all([_this4.storage.get('last_time'), _this4.storage.get('infoPublicApp')]);
      const timeActual = Date.now();
      const time_update = timeActual + 1000 * 60 * 60 * 24; // + 24 horas
      if (last_time && timeActual > last_time) {
        last_time = false;
      }
      if (!last_time || !infoPublicApp) {
        try {
          const response = yield _this4.postData(`dominio=${NameAPP}`, 'getPublicApp');
          console.log('response infoPublicApp', response);
          if (response.validate) {
            yield _this4.storage.set('infoPublicApp', response.data);
            yield _this4.storage.set('last_time', time_update);
            return response.data;
          } else throw response;
        } catch (error) {
          console.error('Error en service getInfoApp', error);
          throw error;
        }
      } else return infoPublicApp;
    })();
  }
  checkSession() {
    var _this5 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (extra = false) {
      try {
        const timeActual = Date.now();
        const [key, nip] = yield Promise.all([_this5.storage.get('key'), _this5.storage.get('nipc')]);
        if (!key || !nip) {
          _this5.closeSession(false, true);
          return;
        }
        const [sessionLimit, sessionExtra] = yield Promise.all([_this5.storage.get('session_limit'), _this5.storage.get('session_extra')]);
        if (sessionLimit) {
          const dssInactive = sessionExtra - timeActual;
          const dssLimit = sessionLimit - timeActual;
          // console.log("Faltan " + (dssLimit / 1000) + ' segundos para llegar al tiempo Limite');
          // console.log("Faltan " + (dssInactive / 1000) + ' segundos para llegar al tiempo de Inactividad');
          if (sessionLimit < timeActual) {
            // console.log("Sesion caducada por el tiempo Limite de sesion: ");
            if (sessionExtra < timeActual) {
              const diff = (timeActual - sessionExtra) / 1000 / 60; // Obteniendo Minutos de diferencia
              // console.log("Sesion caducada por el tiempo de Inactividad: Minutos de Diferencia: " + diff);
              if (diff < 5) _this5.closeSession(true);else _this5.closeSession();
            }
            return dssInactive;
          }
          if (extra) {
            const tiempoExtra = timeActual + 1000 * 60 * 2;
            _this5.storage.set('session_extra', tiempoExtra);
            console.log("Agregando tiempo Extra a la sesion: " + tiempoExtra);
          }
          return dssLimit;
        } else _this5.closeSession();
      } catch (err) {
        console.log("Error en checkSession", err);
        _this5.closeSession(false, true);
      }
    }).apply(this, arguments);
  }
  closeSession() {
    var _this6 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (alerta = false, deleteSession = false) {
      const value = `${alerta}${deleteSession}`;
      console.log("CLOSE_S: ", value);
      yield Promise.all([_this6.storage.remove('session_limit'), _this6.storage.remove('session_extra')]);
      switch (value) {
        case 'falsefalse':
          _this6.navCtrl.navigateRoot('/nip3');
          break;
        case 'falsetrue':
          yield Promise.all([_this6.storage.remove('key'), _this6.storage.remove('nipc')]);
          _this6.navCtrl.navigateRoot('/home');
          break;
        case 'truefalse':
          const toast = yield _this6.toastController.create({
            message: 'Su sesión ha caducado, por favor vuelva a ingresar para continuar',
            position: 'middle',
            duration: 3000
          });
          _this6.navCtrl.navigateRoot('/nip3');
          setTimeout(() => toast.present(), 1000);
          break;
      }
    }).apply(this, arguments);
  }
  loginFastAPP(_x2, _x3) {
    var _this7 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (key, nip, bio = false) {
      const loading = yield _this7.loadingCtrl.create({
        spinner: 'dots',
        message: 'Conectando...'
      });
      loading.present();
      try {
        const result = yield _this7.postData(`key=${key}&nip=${nip}`, 'loginFast');
        console.log('result loginFastAPP', result);
        loading.dismiss();
        if (result.validate == false) {
          _this7.commonUtils.mensajeAlert('Error en Autenticación', result.message);
          if (result.code == 403) {
            if (bio) yield Promise.all([_this7.biometric.deleteCredentials(), _this7.storage.remove('biometric')]);
            _this7.closeSession(false, true);
          }
        } else {
          const time_init = Date.now();
          let sessionLimit = time_init + 1000 * 60 * 15; // 15 minutos
          yield Promise.all([_this7.storage.set('cuenta', result.data.cuenta), _this7.storage.set('usuario', result.data.usuario), _this7.storage.set('perfil', result.data.perfil), _this7.storage.set('config', result.data.info), _this7.storage.set('session_limit', sessionLimit), _this7.storage.set('is2fa', result.data.usuario['2FA'])]);
          _this7.sesionIniciada$.next();
          if (bio) {
            const credentials = {
              username: key,
              password: nip,
              server: `www.${NameAPP}.com`
            };
            yield _this7.biometric.setCredentials(credentials);
          }
          const sessionConf = yield _this7.storage.get('session_config');
          if (sessionConf > 0) {
            sessionLimit = time_init + sessionConf;
            yield _this7.storage.set('session_limit', sessionLimit);
          }
          if (!result.data.info.solicitar2FA) {
            _this7.navCtrl.navigateForward('/inicio', {
              animated: true,
              animationDirection: 'forward'
            });
          } else {
            ;
            const requires2FA = Number(result.data.usuario['2FA_obligatorio']);
            const is2fa = Number(result.data.usuario['2FA']);
            yield Promise.all([_this7.storage.set('requires2FA', requires2FA), _this7.storage.set('is2fa', is2fa),, _this7.storage.set('twoFaAct', true)]);
            _this7.navCtrl.navigateForward('/two-fa', {
              animated: true,
              animationDirection: 'forward',
              queryParams: {
                origin: 'auth'
              }
            });
          }
        }
      } catch (error) {
        console.error('error loginFastAPP', error);
        loading.dismiss();
        if (error == 403) {
          if (bio) yield Promise.all([_this7.biometric.deleteCredentials(), _this7.storage.remove('biometric')]);
          _this7.closeSession(false, true);
        }
        const message = error['message'] || 'No se pudo autentificar el usuario';
        const errNo = error.code || 'desconocido';
        _this7.commonUtils.mensajeAlert('Error al ingresar', `Error ${errNo}: ${message}`);
      }
    }).apply(this, arguments);
  }
  getData(_x4) {
    var _this8 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (type, timeout = 25000) {
      const headers = new _angular_common_http__WEBPACK_IMPORTED_MODULE_8__.HttpHeaders({
        'Content-Type': 'application/x-www-form-urlencoded'
      });
      try {
        return yield (0,rxjs__WEBPACK_IMPORTED_MODULE_9__.firstValueFrom)(_this8.httpClient.get(apiUrl + type, {
          headers
        }) /*.timeout(timeout)*/);
      } catch (err) {
        throw _this8.errorcatcher(err);
      }
    }).apply(this, arguments);
  }
  postDataLoading(_x5, _x6) {
    var _this9 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (credentials, type, loadingText = 'Cargando...') {
      const loading = yield _this9.loadingCtrl.create({
        message: loadingText
      });
      loading.present();
      try {
        yield _this9.getDataDevice();
      } catch (e) {
        loading.dismiss();
        throw e;
      }
      return new Promise((resolve, reject) => {
        const headers = new _angular_common_http__WEBPACK_IMPORTED_MODULE_8__.HttpHeaders({
          'Content-Type': 'application/x-www-form-urlencoded'
        });
        const params = new URLSearchParams(credentials);
        params.append('vAPP', vAPP);
        params.append('nAPP', NameAPP);
        params.append('osAPP', appOS);
        params.append('vOS', osVersion);
        params.append('imei', IMEI);
        params.append('model', model);
        credentials = params.toString();
        setTimeout(() => {
          _this9.httpClient.post(apiUrl + type, credentials, {
            headers
          }).subscribe(res => {
            setTimeout(() => loading.dismiss(), 200);
            resolve(res);
          }, err => {
            const erresponse = _this9.errorcatcher(err);
            setTimeout(() => loading.dismiss(), 200);
            reject(erresponse);
          });
        }, 200);
      });
    }).apply(this, arguments);
  }
  postData2(_x7, _x8) {
    var _this0 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (credentials, type, timeout = 25000) {
      yield _this0.getDataDevice();
      const headers = new _angular_common_http__WEBPACK_IMPORTED_MODULE_8__.HttpHeaders({
        'Content-Type': 'application/x-www-form-urlencoded'
      });
      credentials = _this0.appendDeviceMeta(credentials);
      try {
        return yield (0,rxjs__WEBPACK_IMPORTED_MODULE_9__.firstValueFrom)(_this0.httpClient.post(apiNew + type, credentials, {
          headers
        }) /*.timeout(timeout)*/);
      } catch (err) {
        throw _this0.errorcatcher(err);
      }
    }).apply(this, arguments);
  }
  postData(_x9, _x0) {
    var _this1 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (credentials, type, _timeout = 65000) {
      yield _this1.getDataDevice();
      try {
        return yield (0,rxjs__WEBPACK_IMPORTED_MODULE_9__.firstValueFrom)(_this1.httpPost(credentials, type, _timeout));
      } catch (err) {
        console.log("Mensaje Original", err);
        throw _this1.errorcatcher(err);
      }
    }).apply(this, arguments);
  }
  // Adjunta los metadatos de dispositivo al body urlencoded (antes repetido en
  // httpPost y postData2). Requiere getDataDevice() previo (puebla las vars).
  appendDeviceMeta(credentials) {
    return `${credentials}&vAPP=${vAPP}&nAPP=${NameAPP}&osAPP=${appOS}&vOS=${osVersion}&imei=${IMEI}&model=${model}`;
  }
  httpPost(credentials, type, _timeout = 65000) {
    const headers = new _angular_common_http__WEBPACK_IMPORTED_MODULE_8__.HttpHeaders({
      'Content-Type': 'application/x-www-form-urlencoded'
    });
    credentials = this.appendDeviceMeta(credentials);
    return this.httpClient.post(`${apiUrl}${type}`, credentials, {
      headers
    }).pipe((0,rxjs_operators__WEBPACK_IMPORTED_MODULE_10__.timeout)(_timeout));
  }
  /**
   * @param credentials @string Parametros que se envian
   * @param type @string Nombre de la funcion que va a llamar
   * @param stopIntervalo @milisegundos Tiempo limite para detener la peticion
   * @param ultima @boolean Bandera para realizar la ultima peticion
   */
  postDataRepeatRecursiva() {
    var _this10 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (credentials = "", type = "", stopIntervalo = 15000, ultima = false) {
      yield _this10.getDataDevice();
      return new Promise((resolve, reject) => {
        const peticion = _this10.httpPost(credentials, type, stopIntervalo) /*.timeout(stopIntervalo)*/.subscribe(res => {
          const tiempo_actual = Date.now(); // Obtener el tiempo actual de la respuesta del servidor
          // Valida que exista el objeto con la respuesta correcta para recarga exitosa (1) o con error en recarga (2)
          const respuesta = (res === null || res === void 0 ? void 0 : res.data) && ['1', '2'].includes(res.data.status);
          // const respuesta = res.data && typeof res.data === 'object' && Object.keys(res.data).length > 0;
          // Validar que la respuesta es la esperada para retornar el resultado
          if (respuesta) resolve(res);else if (!ultima) {
            // Validar que no sea la ultima consulta
            if (tiempo_actual - _this10.tiempo_inicio <= _this10.totalEspera) {
              // Validar si el tiempo transcurrido no excedio aun el tiempo total de espera
              resolve(_this10.detenerPeticionRealizarSiguiente(peticion, credentials, type, stopIntervalo, ultima)); // Realizar nuevamente la peticion
            } else {
              res["timeoutError"] = true;
              resolve(res); // Retornar la respuesta que se obtuvo ya que se termino el tiempo maximo de espera
            }
          } else resolve(res); // Retornar respuesta en caso de que ocurrio un error y se recibio una respuesta inesperada
        }, err => {
          console.log("Respuesta error timeout ESPERADO", err.name);
          const tiempo_actual = Date.now(); // Obtener el tiempo actual de la respuesta del servidor
          const erresponse = _this10.errorcatcher(err); // Parsear erorr
          console.log("Respuesta error timeout ESPERADO XXXXXX", erresponse.name);
          if (!ultima) {
            console.log("Respuesta con error");
            if (tiempo_actual - _this10.tiempo_inicio <= _this10.totalEspera) {
              // validar que no es la ultima peticion
              // Si aún no se ha agotado el tiempo total de espera y no es la última petición
              resolve(_this10.detenerPeticionRealizarSiguiente(peticion, credentials, type, stopIntervalo, ultima));
            } else {
              // Configurar el tipo de error y rechazar la promesa
              erresponse[erresponse.name == "TimeoutError" ? "timeoutError" : "errStatusTXN"] = true;
              reject(erresponse);
            }
          } else {
            console.log("Respuesta con error antes de timeout");
            erresponse["errStatusTXN"] = true;
            reject(erresponse); // Retornar el error que resulto
          }
        });
      });
    }).apply(this, arguments);
  }
  /**
   * @param peticionSubscribe Objeto de la peticion
   * @param credentials Parametros que se envian
   * @param type Nombre de la funcion que va a llamar
   * @param stopIntervalo Tiempo limite para detener la peticion
   * @param ultima Bandera para realizar la ultima peticion
   */
  detenerPeticionRealizarSiguiente(peticionSubscribe, credentials, type, stopIntervalo, ultima) {
    console.log("Esperando 3 segundos....");
    return new Promise((resolve, reject) => {
      setTimeout(() => {
        if (peticionSubscribe) peticionSubscribe.unsubscribe(); // Desucribirse de la peticion
        resolve(this.postDataRepeatRecursiva(credentials, type, stopIntervalo, ultima)); // Retornar respuesta
      }, 3000);
    });
  }
  errorcatcher(err) {
    console.log("Error de respuesta de API", err);
    try {
      if (err['status'] == 0) {
        err['message'] = "Error al conectarse al servidor, por favor verifique su conexión a internet";
      } else if (err['status'] == 200) {
        var _err$error;
        const errorResponse = (_err$error = err.error) === null || _err$error === void 0 ? void 0 : _err$error.error;
        if (errorResponse > 0) {
          if (errorResponse == 403) this.closeSession(true); // Token de sesion caduco
          else {
            err.errorno = err['error']['error'];
            err.message = `Error ${errorResponse}: ${err.error.message}`;
          }
        }
      } else if (err['status'] >= 500) {
        err['errorno'] = err['status'];
        err['message'] = "Error de servidor " + err['status'] + ": " + err['statusText'];
        console.log("Status de Respuesta 500: " + err['status']);
      } else if (err['status'] == 401) {
        // Este status se envia cuando el token ha superado su vigencia
        console.log("Error en Vigencia de token");
        err['message'] = "Error " + err['status'] + ": " + err['statusText'];
        this.closeSession(true);
      } else if (err['status'] == 403) {
        // Este status es cuando el Key o NIP no se encuentran registrados o son incorrectos
        console.log("Error en Login");
        this.closeSession(false, true);
        this.commonUtils.mensajeAlert('Error en Autenticación', 'Status: 403 - Estimado cliente, algun dato de acceso es incorrecto, la aplicacion se restablecera y debera ingresar sus datos de acceso nuevamente');
        return 403;
      } else if (err['status'] == null) {
        console.log("Respuesta sin status, name: " + err['name']);
        err['errorno'] = 0;
        err['message'] = err['name'] == 'TimeoutError' ? "El servidor está tardando en responder, por favor vuelve a intentarlo en unos minutos." : "Error desconocido, por favor vuelve a intentarlo o comunícate con soporte.";
      } else {
        console.log("Status de Respuesta: " + err['status']);
        err['errorno'] = err['status'];
        err['message'] = "Error " + err['status'] + ": " + err['statusText'];
      }
      return err;
    } catch (error) {
      console.log("Error al analizar la respuesta de error....");
      console.log(error);
      return err;
    }
  }
  /**
   * getProductosCarriers
   * @description obtiene productos
   * @returns productos o false
   */
  getProductosCarriers() {
    var _this11 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      try {
        const [key, nip, config, pais] = yield Promise.all([_this11.storage.get('key'), _this11.storage.get('nipc'), _this11.storage.get('config'), _this11.storage.get('countrySelect')]);
        if (!key || !nip || !config) throw new Error('No se encontraron datos de sesion');
        const idPais = pais ? pais.codigo : 'MEX';
        const [productos, vProducts] = yield Promise.all([_this11.storage.get(`ProductosTAE_${idPais}`), _this11.storage.get('vProductosTAE')]);
        if (productos && vProducts == config.vProductos && productos.categorias && productos.categorias.length > 0) return productos;else {
          const res = yield _this11.postData(`key=${key}&nip=${nip}&pais=${idPais}`, 'getCarriers');
          console.log('RES getCarriers', res);
          if (!res.success) _this11.errorcatcher(res);else {
            yield Promise.all([_this11.storage.set('vProductosTAE', config.vProductos), _this11.storage.set(`ProductosTAE_${idPais}`, res.data)]);
            console.log(`Guardamos la versión actual del catálogo de Productos: ${config.vProductos}`);
            return res.data;
          }
        }
      } catch (error) {
        console.error('Error en service getProductos', error);
        const message = error.message || 'Error al obtener los productos. Intente de nuevo más tarde';
        _this11.commonUtils.mensajeAlert('Validación', message, '/inicio');
        return false;
      }
    })();
  }
  /**
   * getProductos
   * @description obtiene productos
   * @returns productos o false
   */
  getProductos() {
    var _this12 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (categoria = null, return_all = false) {
      try {
        const [key, nip, config, pais] = yield Promise.all([_this12.storage.get('key'), _this12.storage.get('nipc'), _this12.storage.get('config'), _this12.storage.get('countrySelect')]);
        if (!key || !nip || !config) throw new Error('No se encontraron datos de sesion');
        const idPais = pais ? pais.codigo : 'MEX';
        const [productos, vProducts] = yield Promise.all([_this12.storage.get(`ProductosTAE_${idPais}`), _this12.storage.get('vProductosTAE')]);
        let items = [];
        if (productos.productos) items = productos.productos.filter(producto => producto.CarrierID === categoria);
        if (productos && vProducts == config.vProductos && items.length > 0) {
          return items;
        } else {
          const res = yield _this12.postData(`key=${key}&nip=${nip}&pais=${idPais}&carrierID=${categoria}`, 'getProductosCaract');
          console.log('RES getProducts', res);
          if (!res.success) _this12.errorcatcher(res);else {
            if (vProducts != config.vProductos || items.length == 0) {
              if (!productos.productos || vProducts != config.vProductos) {
                productos.productos = [];
                console.log('setear productos a vacio', productos.productos);
              }
              res.data.productos.forEach(element => {
                productos.productos.push(element);
              });
            }
            yield Promise.all([_this12.storage.set('vProductosTAE', config.vProductos), _this12.storage.set(`ProductosTAE_${idPais}`, productos)]);
            console.log(`Guardamos la versión actual del catálogo de Productos: ${config.vProductos}`);
            if (return_all == true) return productos.productos;else return res.data.productos;
          }
        }
      } catch (error) {
        console.error('Error en service getProductos', error);
        const message = error.message || 'Error al obtener los productos. Intente de nuevo más tarde';
        _this12.commonUtils.mensajeAlert('Validación', message, '/inicio');
        return false;
      }
    }).apply(this, arguments);
  }
  getBanners(section) {
    var _this13 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      try {
        const timeInit = Date.now();
        const [key, nip, tiempoApp] = yield Promise.all([_this13.storage.get('key'), _this13.storage.get('nipc'), _this13.storage.get('banners_storage_time')]);
        if (!tiempoApp || tiempoApp < timeInit) yield _this13.storage.set('banners_storage', false);
        let banners = yield _this13.storage.get('banners_storage');
        if (!banners) {
          const response = yield _this13.postData(`key=${key}&nip=${nip}`, 'obtenerBanners');
          console.log('response getBanners', response);
          if (response.success) {
            banners = response.data;
            yield Promise.all([_this13.storage.set('banners_storage', banners), _this13.storage.set('banners_storage_time', timeInit + 1000 * 60 * 60 * 4)]);
          } else banners = [];
        }
        const filteredBanners = banners.filter(item => item[section] == '1').map(item => ({
          ...item,
          imagen: `${_environments_environment__WEBPACK_IMPORTED_MODULE_1__.environment.CDN_SERVER}tae/${item.urlMovil}`
        }));
        return filteredBanners;
      } catch (error) {
        console.error('Error:', error);
        return [];
      }
    })();
  }
  getCountries() {
    var _this14 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      console.log('getCountries');
      const {
        PAISES
      } = src_app_services_utils_StorageKeys__WEBPACK_IMPORTED_MODULE_3__.storageKeys.CATALOG;
      const dataCountries = yield _this14.storage.get(PAISES);
      if (dataCountries) {
        console.log("Cargando paises desde Storage...", dataCountries);
        return dataCountries;
      }
      try {
        console.log("Cargando paises api...");
        const res = yield _this14.postData(``, 'getPaises');
        if (!res.success) throw res;
        const paises = res.data.paises;
        console.log('re spaises', paises);
        yield _this14.storage.set(PAISES, paises);
        return paises;
      } catch (error) {
        console.error("Error getCountries:", error);
        if ((error === null || error === void 0 ? void 0 : error.error) == 405) return false;
        const errorMessage = error ? error.error ? `Error ${error.error}: ${error.message}` : error.message : "Error al obtener países";
        console.log("Error countries", errorMessage);
        return false;
      }
    })();
  }
  // ====================================== RECARGAS PROGRAMADAS ====================================== //
  // Notas de flujo de recargas programadas
  // 1. Validación de fechas
  //  1.1: Validar que la fecha de inicio sea mayor a la fecha actual (this.commonUtils.validAfterToday(fechaIni)
  //  1.2: Validar que la fecha de fin sea mayor a la fecha de inicio (this.commonUtils.validRangDates(fechaIni, fechaFin))
  // 2. Calcular la fecha programada: this.calcDateProg(data) -> this.postData(uri, 'calcularFechaProgramada')
  // 3. Guardar la recarga programada: this.handleProg(status, type, dataForm) -> this.postData(uri, 'saveRecargaProgramada')
  /**
   * calcDateProg
   * @description Calcula la fecha programada
   * @param dataForm datos del formulario
   * @returns boolean
   */
  calcDateProg(dataForm) {
    var _this15 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const loading = yield _this15.loadingCtrl.create({
        message: 'Calculando fecha programada...'
      });
      try {
        const {
          key,
          nip,
          fechaIni,
          fechaFin,
          hora,
          frecuencia
        } = dataForm;
        const data = {
          key,
          nip,
          fechaIni,
          fechaFin,
          hora,
          frecuencia
        };
        let resToday;
        if (frecuencia == 0) resToday = _this15.commonUtils.validAfterToday(fechaIni, hora, true);else resToday = _this15.commonUtils.validAfterToday(fechaIni);
        if (!resToday) return false;
        if (frecuencia != 0) {
          // agregamos dias en caso de ser semanal, quincenal o mensual
          const res = _this15.commonUtils.validRangDates(fechaIni, fechaFin); // validamos las fechas
          if (!res) return false;
          data['D1'] = dataForm.D1;
          if (frecuencia == 2) data['D2'] = dataForm.D2; // agregamos el segundo dia en caso de ser quincenal
        }
        console.log('data calcDateProg', data);
        loading.present();
        const uri = _this15.commonUtils.serializeParams(data);
        const res = yield _this15.postData(uri, 'calcularFechaProgramada');
        loading.dismiss();
        console.log('res calcDateProg', res);
        if (!res.success) {
          _this15.commonUtils.mensajeAlert('Error', `${res.error} - ${res.message}`);
          return false;
        }
        const fecha = new Date(res.data);
        const opciones = {
          weekday: 'long',
          year: 'numeric',
          month: 'long',
          day: 'numeric',
          hour: 'numeric',
          minute: 'numeric'
        };
        const nota = "Tu próxima recarga se programará el " + fecha.toLocaleDateString('es-MX', opciones) + ". ¿Deseas continuar?";
        return yield _this15.mostrarAlertaConfirmacion('Fecha de próxima recarga', nota, 'Programar');
      } catch (error) {
        console.error('Error en calcDateProg', error);
        loading.dismiss();
        _this15.commonUtils.mensajeAlert('Error', 'Ocurrió un error al calcular la próxima recarga, por favor intenta de nuevo');
        return false;
      }
    })();
  }
  /**
   * handleProg: Guarda o edita la recarga programada
   * @param status 0: borrador, 1: programada
   * @param type edit o save
   * @param dataForm datos del formulario
   * @returns
   */
  handleProg(status, type, dataForm) {
    var _this16 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const loading = yield _this16.loadingCtrl.create({
        message: type === 'edit' ? 'Cargando...' : 'Programando recarga...'
      });
      try {
        if (dataForm.invalid) {
          _this16.commonUtils.mensajeAlert('Error', 'Por favor, llena todos los campos');
          return;
        }
        const [key, nip] = yield Promise.all([_this16.storage.get('key'), _this16.storage.get('nipc')]);
        const {
          categoria,
          carrier,
          codigo,
          monto,
          frecuencia,
          referencia,
          hora,
          fecha
        } = dataForm;
        const data = {
          key,
          nip,
          categoria,
          carrier,
          codigo,
          monto,
          status,
          type,
          frecuencia,
          referencia,
          hora,
          fechaIni: fecha,
          fechaFin: frecuencia != 0 ? dataForm.fecha2 : fecha
        };
        // Paso 0: Ajustar datos de fecha segun frecuencia y agregar id en caso de edicion
        if (frecuencia !== 0) {
          data['D1'] = frecuencia == 1 ? dataForm.diaMes : frecuencia == 2 ? dataForm.diaQ1 : dataForm.diaSemana;
          if (frecuencia == 2) data['D2'] = dataForm.diaQ2;
        }
        if (type === 'edit') data['id'] = dataForm.id;
        // Paso 1: Calcular la fecha programada y confirmacion del usuario
        if (status === 0) {
          const confirm = yield _this16.mostrarAlertaConfirmacion('Guardar como borrador', '¿Estás seguro de guardar la recarga como borrador?', 'Guardar borrador');
          if (!confirm) return false;
        } else {
          const resCalc = yield _this16.calcDateProg(data);
          if (!resCalc) return;
        }
        // Paso 2: Guardar la recarga programada
        loading.present();
        const uri = _this16.commonUtils.serializeParams(data);
        const res = yield _this16.postData(uri, 'saveRecargaProgramada');
        console.log('res saveProg', res);
        loading.dismiss();
        if (!res.success) {
          _this16.commonUtils.mensajeAlert('Error', `${res.error} - ${res.message}`);
          return false;
        }
        _this16.commonUtils.mensajeAlert('Éxito', res.message, '/recarga-programada');
        return true;
      } catch (error) {
        console.error('Error en handleProg', error);
        loading.dismiss();
        _this16.commonUtils.mensajeAlert('Error', 'Ocurrió un error al guardar la recarga programada, por favor intentarlo más tarde');
        return false;
      }
    })();
  }
  /** true solo con el botón de confirmar: tocar fuera o «Atrás» de Android cuentan como no. */
  mostrarAlertaConfirmacion(header, message, textoConfirmar) {
    var _this17 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const alert = yield _this17.alertCtrl.create({
        header,
        message,
        buttons: [{
          text: 'Cancelar',
          role: 'cancel'
        }, {
          text: textoConfirmar,
          role: 'confirm'
        }]
      });
      yield alert.present();
      const {
        role
      } = yield alert.onDidDismiss();
      return role === 'confirm';
    })();
  }
}
_AuthService = AuthService;
_AuthService.ɵfac = function AuthService_Factory(t) {
  return new (t || _AuthService)(_angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵinject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_12__.Platform), _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵinject"](_angular_common_http__WEBPACK_IMPORTED_MODULE_8__.HttpClient), _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵinject"](_ionic_storage__WEBPACK_IMPORTED_MODULE_4__.Storage), _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵinject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_13__.LoadingController), _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵinject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_12__.NavController), _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵinject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_13__.ToastController), _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵinject"](_utils_common_utils__WEBPACK_IMPORTED_MODULE_5__.commonUtilsProvider), _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵinject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_13__.AlertController), _angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵinject"](_biometric_biometric_service__WEBPACK_IMPORTED_MODULE_6__.BiometricService));
};
_AuthService.ɵprov = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_11__["ɵɵdefineInjectable"]({
  token: _AuthService,
  factory: _AuthService.ɵfac,
  providedIn: 'root'
});

/***/ }),

/***/ 97570:
/*!*********************************************************!*\
  !*** ./src/app/services/auth-service/events.service.ts ***!
  \*********************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

"use strict";
__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   EventsService: () => (/* binding */ EventsService)
/* harmony export */ });
/* harmony import */ var rxjs__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! rxjs */ 10819);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @angular/core */ 37580);
var _EventsService;


class EventsService {
  constructor() {
    this.event$ = new rxjs__WEBPACK_IMPORTED_MODULE_0__.Subject();
    this.notification$ = new rxjs__WEBPACK_IMPORTED_MODULE_0__.Subject();
    this.cuenta$ = new rxjs__WEBPACK_IMPORTED_MODULE_0__.Subject();
    this.usuario$ = new rxjs__WEBPACK_IMPORTED_MODULE_0__.Subject();
    this.perfil$ = new rxjs__WEBPACK_IMPORTED_MODULE_0__.Subject();
    this.config$ = new rxjs__WEBPACK_IMPORTED_MODULE_0__.Subject();
    this.accountData$ = new rxjs__WEBPACK_IMPORTED_MODULE_0__.Subject();
    //console.log('eventos en el service', this.event$);
  }
  getNotification$() {
    return this.notification$.asObservable();
  }
  getCuenta$() {
    return this.cuenta$.asObservable();
  }
  getUsuario$() {
    return this.usuario$.asObservable();
  }
  getPerfil$() {
    return this.perfil$.asObservable();
  }
  getConfig$() {
    return this.config$.asObservable();
  }
  getAccount$() {
    return this.accountData$.asObservable();
  }
}
_EventsService = EventsService;
_EventsService.ɵfac = function EventsService_Factory(t) {
  return new (t || _EventsService)();
};
_EventsService.ɵprov = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineInjectable"]({
  token: _EventsService,
  factory: _EventsService.ɵfac,
  providedIn: 'root'
});

/***/ }),

/***/ 15405:
/*!*********************************************************!*\
  !*** ./src/app/services/biometric/biometric.service.ts ***!
  \*********************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

"use strict";
__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   BiometricService: () => (/* binding */ BiometricService)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var _capgo_capacitor_native_biometric__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @capgo/capacitor-native-biometric */ 30520);
/* harmony import */ var src_environments_environment__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! src/environments/environment */ 45312);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! @ionic/angular */ 78205);
/* harmony import */ var _utils_common_utils__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! ../utils/common-utils */ 31860);
/* harmony import */ var _ionic_storage__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! @ionic/storage */ 60850);

var _BiometricService;






class BiometricService {
  constructor(platform, commonUtils, storage) {
    this.platform = platform;
    this.commonUtils = commonUtils;
    this.storage = storage;
  }
  isAvailable() {
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      try {
        const fingerprint = yield _capgo_capacitor_native_biometric__WEBPACK_IMPORTED_MODULE_1__.NativeBiometric.isAvailable();
        return fingerprint.isAvailable;
      } catch (error) {
        console.error('Error en isAvailable', error);
        return false;
      }
    })();
  }
  biometricAvailable() {
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      try {
        const fingerprint = yield _capgo_capacitor_native_biometric__WEBPACK_IMPORTED_MODULE_1__.NativeBiometric.isAvailable();
        if (!fingerprint.isAvailable) {
          console.log("Biometría Inactiva:", fingerprint.errorCode);
          return false;
        }
        switch (fingerprint.biometryType) {
          case _capgo_capacitor_native_biometric__WEBPACK_IMPORTED_MODULE_1__.BiometryType.FACE_ID:
            return 'Face ID';
          case _capgo_capacitor_native_biometric__WEBPACK_IMPORTED_MODULE_1__.BiometryType.FACE_AUTHENTICATION:
            return 'Rostro';
          case _capgo_capacitor_native_biometric__WEBPACK_IMPORTED_MODULE_1__.BiometryType.FINGERPRINT:
            return 'Huella';
          default:
            console.warn("Tipo de biometryType desconocido:", fingerprint.biometryType);
            return false;
        }
      } catch (error) {
        console.error("Error en biometría disponible:", error);
        return false;
      }
    })();
  }
  validateBiometric(labelBio) {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      try {
        _this.application = src_environments_environment__WEBPACK_IMPORTED_MODULE_2__.environment.APPLICATION;
        const options = {
          reason: "Desbloqueo por Huella Dactilar o Rostro",
          title: _this.application.toUpperCase(),
          subtitle: `Usa tu ${labelBio} para iniciar sesión`,
          negativeButtonText: "Cancelar",
          ...(_this.platform.is("ios") && {
            fallbackTitle: "Ingresar con contraseña"
          }),
          ...(_this.platform.is("android") && {
            maxAttempts: 3
          })
        };
        const verify = yield _capgo_capacitor_native_biometric__WEBPACK_IMPORTED_MODULE_1__.NativeBiometric.verifyIdentity(options).then(() => true).catch(error => {
          _this.errorVerify(error.code);
          return false;
        });
        console.log('verify', verify);
        if (!verify) return false;
        const credentials = yield _this.getCrendentials();
        if (!credentials) {
          _this.commonUtils.mensajeAlert('Error en credenciales', 'No fue posible verificar su identidad, por favor ingrese con los datos que se solicitan de forma manual');
          return false;
        }
        return credentials;
      } catch (error) {
        console.error('Error en validateBiometric', error);
        const message = error.message || 'Error inesperado, por favor intente de nuevo.';
        _this.commonUtils.mensajeAlert('Ups... algo salió mal', message);
        return false;
      }
    })();
  }
  errorVerify(errorVerify) {
    if (errorVerify == 16) return Promise.resolve();
    const errorMessages = {
      0: 'Error desconocido',
      1: 'No se pudo autentificar el usuario.',
      2: 'La función de autentificación ha sido bloqueada por el dispositivo.',
      3: 'No se pudo autentificar el usuario.',
      4: 'La función de autentificación ha sido bloqueada por el dispositivo durante 30 segundos.',
      10: 'No se pudo autentificar el usuario.',
      11: 'Proceso cancelado por el dispositivo.',
      12: 'Contexto inválido.',
      13: 'El proceso no es interactivo.',
      14: 'No fue posible obtener sus datos de acceso.',
      15: 'Proceso cancelado por el dispositivo.',
      17: 'No se pudo autentificar el usuario.'
    };
    const message = errorMessages[errorVerify] || 'Error desconocido. No fue posible autentificar el usuario.';
    this.commonUtils.mensajeAlert('Error en Auntentificación', `Error ${errorVerify}: ${message}`);
  }
  getCrendentials() {
    var _this2 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      try {
        _this2.application = src_environments_environment__WEBPACK_IMPORTED_MODULE_2__.environment.APPLICATION;
        return yield _capgo_capacitor_native_biometric__WEBPACK_IMPORTED_MODULE_1__.NativeBiometric.getCredentials({
          server: `www.${_this2.application}.com`
        });
      } catch (error) {
        console.error('Error en getCrendentials', error);
        return false;
      }
    })();
  }
  setCredentials(credentials) {
    var _this3 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      try {
        yield _capgo_capacitor_native_biometric__WEBPACK_IMPORTED_MODULE_1__.NativeBiometric.setCredentials(credentials);
        yield _this3.storage.set('biometric', true);
        return true;
      } catch (error) {
        console.error('Error en setCrendentials', error);
        yield _this3.storage.set('biometric', false);
        return false;
      }
    })();
  }
  deleteCredentials() {
    var _this4 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      _this4.application = src_environments_environment__WEBPACK_IMPORTED_MODULE_2__.environment.APPLICATION;
      yield _capgo_capacitor_native_biometric__WEBPACK_IMPORTED_MODULE_1__.NativeBiometric.deleteCredentials({
        server: `www.${_this4.application}.com`
      });
    })();
  }
}
_BiometricService = BiometricService;
_BiometricService.ɵfac = function BiometricService_Factory(t) {
  return new (t || _BiometricService)(_angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵinject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_6__.Platform), _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵinject"](_utils_common_utils__WEBPACK_IMPORTED_MODULE_3__.commonUtilsProvider), _angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵinject"](_ionic_storage__WEBPACK_IMPORTED_MODULE_4__.Storage));
};
_BiometricService.ɵprov = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_5__["ɵɵdefineInjectable"]({
  token: _BiometricService,
  factory: _BiometricService.ɵfac,
  providedIn: 'root'
});

/***/ }),

/***/ 93525:
/*!*************************************************************!*\
  !*** ./src/app/services/crashlytics/crashlytics.service.ts ***!
  \*************************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

"use strict";
__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   CrashlyticsService: () => (/* binding */ CrashlyticsService)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @ionic/angular */ 78205);

var _CrashlyticsService;


// Servicio en desouso por incompatibilidad en ios
class CrashlyticsService {
  constructor(platform) {
    this.platform = platform;
  }
  setEnabled(enabled) {
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {})();
  } // if (!this.platform.is('capacitor')) return;
  // try {
  //   await FirebaseAnalytics.setEnabled({enabled});
  //   await FirebaseCrashlytics.setEnabled({enabled});
  //   const options: SetConsentOptions = {
  //     type: ConsentType.AnalyticsStorage,
  //     status: ConsentStatus.Granted
  //   };
  //   await FirebaseAnalytics.setConsent(options);
  // } catch (error) {
  //   console.error('Error al habilitar Firebase Crashlytics', error);
  // }
  logAnalytics(event, method) {
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {})();
  } // if (!this.platform.is('capacitor')) return;
  // try {
  //   await FirebaseAnalytics.logEvent({name: event, params: {method}});
  // } catch (error) {
  //   console.error('Error al registrar evento en Firebase Analytics', error);
  // }
  /**
   * Registra un error en Firebase Crashlytics
   * @param message - Mensaje descriptivo del error
   * @param error - Objeto de error que contiene la información detallada
   */
  sendError(message, error) {
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {})();
  } // if (!this.platform.is('capacitor')) return;
  // try {
  //   this.logFirebase(`message: ${message}`);
  //   this.logFirebase(`stack: ${JSON.stringify(error)}`);
  //   const stacktrace = await StackTrace.fromError(error);
  //   const recordExc: RecordExceptionOptions = { message, stacktrace };
  //   await FirebaseCrashlytics.recordException(recordExc);
  // } catch (error) {
  //   console.error('Error al enviar a Firebase Crashlytics', error);
  //   await FirebaseCrashlytics.log({ message: `Error al enviar a Firebase Crashlytics - ${error.message}` });
  // } finally {
  //   await FirebaseCrashlytics.sendUnsentReports();
  // }
  /**
   * Elimina reportes no enviados almacenados en el dispositivo
   */
  deleteUnsentReports() {
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {})();
  } // if (!this.platform.is('capacitor')) return;
  // try {
  //   await FirebaseCrashlytics.deleteUnsentReports();
  // } catch (error) {
  //   console.error('Error al borrar reportes no enviados', error);
  //   await FirebaseCrashlytics.log({ message: `Error al borrar reportes no enviados - ${error.message}` });
  //   await FirebaseCrashlytics.sendUnsentReports();
  // }
  /**
   * Registra un log en Firebase Crashlytics
   * @param message - Mensaje del log a registrar
  */
  logFirebase(message) {
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {})();
  } // if (!this.platform.is('capacitor')) return;
  // try {
  //   await FirebaseCrashlytics.log({ message });
  // } catch (error) {
  //   console.error('Error al registrar log en Firebase Crashlytics', error);
  // }
  // /**
  //  * Define la key y el valor de un custom key en Firebase Crashlytics
  //  * @param key - Nombre de la key
  //  * @param value - Valor de la key
  //  * @param type - Tipo de dato de la key
  // */
  setCustomKey(_x) {
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* ({
      key,
      value,
      type
    }) {}).apply(this, arguments);
  } // if (!this.platform.is('capacitor')) return;
  // try {
  //   await FirebaseCrashlytics.setCustomKey({ key, value, type });
  // } catch (error) {
  //   console.error('Error al registrar custom key en Firebase Crashlytics', error);
  // }
  crash(message) {
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {})();
  } // if (!this.platform.is('capacitor')) return;
  // try {
  //   const options = { message } as CrashOptions;
  //   await FirebaseCrashlytics.crash(options);
  // } catch (error) {
  //   console.error('Error al forzar un crash en Firebase Crashlytics', error);
  // }
}
_CrashlyticsService = CrashlyticsService;
_CrashlyticsService.ɵfac = function CrashlyticsService_Factory(t) {
  return new (t || _CrashlyticsService)(_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵinject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_2__.Platform));
};
_CrashlyticsService.ɵprov = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineInjectable"]({
  token: _CrashlyticsService,
  factory: _CrashlyticsService.ɵfac,
  providedIn: 'root'
});

/***/ }),

/***/ 16735:
/*!***********************************************!*\
  !*** ./src/app/services/push/push.service.ts ***!
  \***********************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

"use strict";
__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   PushService: () => (/* binding */ PushService)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var _capacitor_core__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @capacitor/core */ 14070);
/* harmony import */ var _capacitor_firebase_messaging__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @capacitor-firebase/messaging */ 76635);
/* harmony import */ var rxjs__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! rxjs */ 10819);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _ionic_storage__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @ionic/storage */ 60850);
/* harmony import */ var _auth_service_auth_service__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! ../auth-service/auth-service */ 74154);

var _PushService;






const CANAL = 'general';
const CLAVE_REGISTRO = 'push_registro';
const RENOVAR_MS = 24 * 60 * 60 * 1000;
class PushService {
  constructor(storage, authService) {
    this.storage = storage;
    this.authService = authService;
    this.recibida$ = new rxjs__WEBPACK_IMPORTED_MODULE_5__.Subject();
    this.abierta$ = new rxjs__WEBPACK_IMPORTED_MODULE_5__.Subject();
    this.iniciado = false;
    this.permitido = false;
    this.cola = Promise.resolve();
    this.authService.sesionIniciada$.subscribe(() => this.registrar());
  }
  iniciar() {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      if (_this.iniciado || !_capacitor_core__WEBPACK_IMPORTED_MODULE_1__.Capacitor.isNativePlatform()) return;
      _this.iniciado = true;
      try {
        yield _capacitor_firebase_messaging__WEBPACK_IMPORTED_MODULE_2__.FirebaseMessaging.addListener('notificationActionPerformed', e => _this.abierta$.next(_this.datos(e.notification)));
        yield _capacitor_firebase_messaging__WEBPACK_IMPORTED_MODULE_2__.FirebaseMessaging.addListener('notificationReceived', e => _this.recibida$.next(_this.datos(e.notification)));
        yield _capacitor_firebase_messaging__WEBPACK_IMPORTED_MODULE_2__.FirebaseMessaging.addListener('tokenReceived', e => _this.registrar(e.token));
        if (_capacitor_core__WEBPACK_IMPORTED_MODULE_1__.Capacitor.getPlatform() === 'android') {
          yield _capacitor_firebase_messaging__WEBPACK_IMPORTED_MODULE_2__.FirebaseMessaging.createChannel({
            id: CANAL,
            name: 'Notificaciones',
            importance: _capacitor_firebase_messaging__WEBPACK_IMPORTED_MODULE_2__.Importance.High,
            visibility: _capacitor_firebase_messaging__WEBPACK_IMPORTED_MODULE_2__.Visibility.Public,
            vibration: true
          });
        }
        let {
          receive
        } = yield _capacitor_firebase_messaging__WEBPACK_IMPORTED_MODULE_2__.FirebaseMessaging.checkPermissions();
        if (receive === 'prompt' || receive === 'prompt-with-rationale') {
          receive = (yield _capacitor_firebase_messaging__WEBPACK_IMPORTED_MODULE_2__.FirebaseMessaging.requestPermissions()).receive;
        }
        _this.permitido = receive === 'granted';
        yield _this.registrar();
      } catch (error) {
        console.error('Error al iniciar las notificaciones', error);
      }
    })();
  }
  registrar(token) {
    if (!this.iniciado || !this.permitido) return Promise.resolve();
    this.cola = this.cola.then(() => this.enviarToken(token)).catch(error => console.error('Error al registrar el token de notificaciones', error));
    return this.cola;
  }
  enviarToken(tokenNuevo) {
    var _this2 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const token = tokenNuevo || (yield _capacitor_firebase_messaging__WEBPACK_IMPORTED_MODULE_2__.FirebaseMessaging.getToken()).token;
      if (!token) return;
      const [key, previo] = yield Promise.all([_this2.storage.get('key'), _this2.storage.get(CLAVE_REGISTRO)]);
      const llave = key || '';
      if (previo && previo.token === token && previo.key === llave && Date.now() - previo.fecha < RENOVAR_MS) return;
      const datos = new URLSearchParams();
      if (llave) datos.append('key', llave);
      datos.append('push_token', token);
      datos.append('plataforma', _capacitor_core__WEBPACK_IMPORTED_MODULE_1__.Capacitor.getPlatform());
      const res = yield _this2.authService.postData(datos.toString(), 'registerPushToken');
      if (res && res.success) {
        yield _this2.storage.set(CLAVE_REGISTRO, {
          token,
          key: llave,
          fecha: Date.now()
        });
      }
    })();
  }
  datos(notificacion) {
    const data = notificacion && notificacion.data ? notificacion.data : {};
    return {
      ...data,
      titulo: data.titulo || (notificacion === null || notificacion === void 0 ? void 0 : notificacion.title) || '',
      descripcion: data.descripcion || (notificacion === null || notificacion === void 0 ? void 0 : notificacion.body) || ''
    };
  }
}
_PushService = PushService;
_PushService.ɵfac = function PushService_Factory(t) {
  return new (t || _PushService)(_angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵinject"](_ionic_storage__WEBPACK_IMPORTED_MODULE_3__.Storage), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵinject"](_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_4__.AuthService));
};
_PushService.ɵprov = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdefineInjectable"]({
  token: _PushService,
  factory: _PushService.ɵfac,
  providedIn: 'root'
});

/***/ }),

/***/ 33892:
/*!******************************************************!*\
  !*** ./src/app/services/session/rutas-sin-sesion.ts ***!
  \******************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

"use strict";
__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   RUTAS_SIN_SESION: () => (/* binding */ RUTAS_SIN_SESION)
/* harmony export */ });
/**
 * Pantallas que se usan SIN sesión iniciada (login, NIP, registro…).
 *
 * - app.component.ts: en ellas no revisa si la sesión caducó.
 * - ChatwootService: en ellas cierra el chat de la cuenta y no avisa de sus mensajes (p. ej. al bloquearse la app por
 *   inactividad y pasar a /nip3, nadie que tome el teléfono ve la conversación).
 *
 * Se compara con String.includes() (así lo hacía app.component.ts), por eso es un texto separado por «|».
 */
const RUTAS_SIN_SESION = "/home|/nip|/nip2|/nip3|/advice-nip|/login|/signup|/token|/login/login-modal|/slides|/confirmar|/change-password|/two-fa";

/***/ }),

/***/ 16893:
/*!*****************************************************!*\
  !*** ./src/app/services/session/session.service.ts ***!
  \*****************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

"use strict";
__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   SessionService: () => (/* binding */ SessionService)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var _utils_StorageKeys__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ../utils/StorageKeys */ 20548);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _utils_storage__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ../utils/storage */ 11372);

var _SessionService;



/**
 * SessionService — acceso TIPADO a la sesión/almacenamiento.
 *
 * Centraliza las claves de storage (hoy hay ~294 accesos con strings mágicos
 * dispersos pese a existir StorageKeys.ts) y el formato del string de
 * credenciales `key=...&nip=...` que ~39 pages arman a mano.
 *
 * Migración recomendada: sustituir en las pages
 *   const key = await this.storage.get('key'); const nip = await this.storage.get('nipc');
 *   const params = `key=${key}&nip=${nip}&...`;
 * por
 *   const params = await this.session.credentials({ otroParam: x });
 */
class SessionService {
  constructor(storage) {
    this.storage = storage;
  }
  // --- Credenciales de sesión ----------------------------------------------
  getKey() {
    return this.storage.getData(_utils_StorageKeys__WEBPACK_IMPORTED_MODULE_1__.storageKeys.USER.KEY);
  }
  getNip() {
    return this.storage.getData(_utils_StorageKeys__WEBPACK_IMPORTED_MODULE_1__.storageKeys.USER.NIP);
  }
  getPerfil() {
    return this.storage.getData(_utils_StorageKeys__WEBPACK_IMPORTED_MODULE_1__.storageKeys.USER.PERFIL);
  }
  getCuenta() {
    return this.storage.getData(_utils_StorageKeys__WEBPACK_IMPORTED_MODULE_1__.storageKeys.USER.CUENTA);
  }
  getUsuario() {
    return this.storage.getData(_utils_StorageKeys__WEBPACK_IMPORTED_MODULE_1__.storageKeys.USER.USER);
  }
  /**
   * Devuelve el string urlencoded `key=...&nip=...` con la sesión actual,
   * más cualquier parámetro de negocio extra. Si falta key/nip devuelve solo
   * los extras (el caller decide si es sesión obligatoria).
   */
  credentials() {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (extra = {}) {
      const params = new URLSearchParams();
      const key = yield _this.getKey();
      const nip = yield _this.getNip();
      if (key) {
        params.append('key', key);
      }
      if (nip) {
        params.append('nip', nip);
      }
      for (const [k, v] of Object.entries(extra)) {
        if (v !== undefined && v !== null) {
          params.append(k, String(v));
        }
      }
      return params.toString();
    }).apply(this, arguments);
  }
  // --- Helpers genéricos tipados -------------------------------------------
  get(key) {
    return this.storage.getData(key);
  }
  set(key, data) {
    return this.storage.setData(key, data);
  }
  remove(key) {
    return this.storage.removeData(key);
  }
  /** ¿Hay sesión activa? (existe key) */
  isLoggedIn() {
    var _this2 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const key = yield _this2.getKey();
      return !!key;
    })();
  }
}
_SessionService = SessionService;
_SessionService.ɵfac = function SessionService_Factory(t) {
  return new (t || _SessionService)(_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵinject"](_utils_storage__WEBPACK_IMPORTED_MODULE_2__.StorageProvider));
};
_SessionService.ɵprov = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdefineInjectable"]({
  token: _SessionService,
  factory: _SessionService.ɵfac,
  providedIn: 'root'
});

/***/ }),

/***/ 99733:
/*!****************************************************!*\
  !*** ./src/app/services/ui/ui-feedback.service.ts ***!
  \****************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

"use strict";
__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   UiFeedbackService: () => (/* binding */ UiFeedbackService)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var _utils_common_utils__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ../utils/common-utils */ 31860);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @ionic/angular */ 37401);

var _UiFeedbackService;



/**
 * UiFeedbackService — alertas / toasts / confirmaciones / loading unificados.
 *
 * Hoy hay duplicación amplia: `alertError` definido DOS veces (auth-service y
 * common-utils), 39 pages inyectan AlertController directo, 17 definen su propio
 * presentToast, y 60+ usan LoadingController por separado. Este servicio centraliza
 * todo eso en una sola fuente.
 *
 * Migración: reemplazar `this.commonUtils.mensajeAlert(...)`, toasts ad-hoc y
 * bloques manuales de loading por estos métodos.
 */
class UiFeedbackService {
  constructor(alertCtrl, toastCtrl, loadingCtrl) {
    this.alertCtrl = alertCtrl;
    this.toastCtrl = toastCtrl;
    this.loadingCtrl = loadingCtrl;
  }
  /** Alerta simple con botón Aceptar. */
  alert(_x) {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (message, header = '', okText = 'Aceptar') {
      const a = yield _this.alertCtrl.create({
        header: (0,_utils_common_utils__WEBPACK_IMPORTED_MODULE_1__.textoPlanoAlerta)(header),
        message: (0,_utils_common_utils__WEBPACK_IMPORTED_MODULE_1__.textoPlanoAlerta)(message),
        buttons: [okText]
      });
      yield a.present();
    }).apply(this, arguments);
  }
  /** Alerta de error (sustituye los dos `alertError` duplicados). */
  error(message, header = 'Error') {
    return this.alert(message, header);
  }
  /** Toast breve. */
  toast(_x2) {
    var _this2 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (message, duration = 2500, color) {
      const t = yield _this2.toastCtrl.create({
        message,
        duration,
        color,
        position: 'bottom'
      });
      yield t.present();
    }).apply(this, arguments);
  }
  /** Confirmación; resuelve true si el usuario acepta. okText: el verbo de la acción ("Eliminar"), no "Sí". */
  confirm(_x3, _x4, _x5) {
    var _this3 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (message, header, okText, cancelText = 'Cancelar') {
      return new Promise(/*#__PURE__*/function () {
        var _ref = (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (resolve) {
          const a = yield _this3.alertCtrl.create({
            header: (0,_utils_common_utils__WEBPACK_IMPORTED_MODULE_1__.textoPlanoAlerta)(header),
            message: (0,_utils_common_utils__WEBPACK_IMPORTED_MODULE_1__.textoPlanoAlerta)(message),
            buttons: [{
              text: cancelText,
              role: 'cancel',
              handler: () => resolve(false)
            }, {
              text: okText,
              role: 'confirm',
              handler: () => resolve(true)
            }]
          });
          // Si se cierra por backdrop/gesto, resolver false.
          a.onDidDismiss().then(d => {
            if (d.role !== 'confirm') {
              resolve(false);
            }
          });
          yield a.present();
        });
        return function (_x6) {
          return _ref.apply(this, arguments);
        };
      }());
    }).apply(this, arguments);
  }
  // --- Loading helpers ------------------------------------------------------
  showLoading() {
    var _this4 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (message = 'Cargando...') {
      const l = yield _this4.loadingCtrl.create({
        message
      });
      yield l.present();
      return l;
    }).apply(this, arguments);
  }
  /** Cierra cualquier loading abierto de forma segura. */
  dismissLoading(loading) {
    var _this5 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      try {
        if (loading) {
          yield loading.dismiss();
        } else {
          yield _this5.loadingCtrl.dismiss().catch(() => {});
        }
      } catch {/* noop */}
    })();
  }
}
_UiFeedbackService = UiFeedbackService;
_UiFeedbackService.ɵfac = function UiFeedbackService_Factory(t) {
  return new (t || _UiFeedbackService)(_angular_core__WEBPACK_IMPORTED_MODULE_2__["ɵɵinject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_3__.AlertController), _angular_core__WEBPACK_IMPORTED_MODULE_2__["ɵɵinject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_3__.ToastController), _angular_core__WEBPACK_IMPORTED_MODULE_2__["ɵɵinject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_3__.LoadingController));
};
_UiFeedbackService.ɵprov = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_2__["ɵɵdefineInjectable"]({
  token: _UiFeedbackService,
  factory: _UiFeedbackService.ɵfac,
  providedIn: 'root'
});

/***/ }),

/***/ 27823:
/*!****************************************************!*\
  !*** ./src/app/services/ui/zona-segura.service.ts ***!
  \****************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

"use strict";
__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   ZonaSeguraService: () => (/* binding */ ZonaSeguraService)
/* harmony export */ });
/* harmony import */ var _angular_router__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @angular/router */ 95072);
/* harmony import */ var rxjs_operators__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! rxjs/operators */ 51567);
/* harmony import */ var _capacitor_core__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! @capacitor/core */ 14070);
/* harmony import */ var _capacitor_keyboard__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @capacitor/keyboard */ 90004);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! @angular/core */ 37580);
var _ZonaSeguraService;






/**
 * ZonaSeguraService — que los encabezados nunca queden debajo de la barra de estado.
 *
 * Los encabezados bajan lo que mide la zona segura de arriba (`.ios ion-header` en `*_global.scss`).
 * En Android 15 la app va de borde a borde y el WebView a veces reporta `env(safe-area-inset-top)` = 0
 * por un rato (visto en el emulador al entrar a Favoritos justo después del login: el encabezado subió
 * los 49 px de la barra). Mientras tanto los botones de arriba (atrás, «+», el «Cancelar» de los modales)
 * quedan debajo de la barra de estado y Android no deja tocarlos: «el botón Cancelar no funciona».
 *
 * Aquí se mide la zona segura y se guarda la MAYOR vista con el mismo ancho de pantalla en
 * `--app-zona-arriba`; los estilos usan `max(env(safe-area-inset-top), var(--app-zona-arriba))`, así que
 * un cero pasajero ya no sube el encabezado. Al girar la pantalla (otro ancho) se vuelve a medir desde cero.
 * En iPhone y en Android sin borde a borde no cambia nada: el valor es el mismo que da env().
 */
class ZonaSeguraService {
  constructor(router) {
    this.router = router;
    this.ancho = 0;
    this.arriba = 0;
  }
  iniciar() {
    if (this.sonda) return;
    const sonda = document.createElement('div');
    sonda.setAttribute('aria-hidden', 'true');
    sonda.style.cssText = 'position:fixed;top:0;left:0;width:0;height:0;visibility:hidden;pointer-events:none;' + 'padding-top:env(safe-area-inset-top)';
    document.body.appendChild(sonda);
    this.sonda = sonda;
    this.ancho = window.innerWidth;
    const medir = () => this.medir();
    medir();
    window.addEventListener('resize', medir);
    window.addEventListener('orientationchange', () => setTimeout(medir, 300));
    this.router.events.pipe((0,rxjs_operators__WEBPACK_IMPORTED_MODULE_2__.filter)(e => e instanceof _angular_router__WEBPACK_IMPORTED_MODULE_3__.NavigationEnd)).subscribe(() => setTimeout(medir, 50));
    if (_capacitor_core__WEBPACK_IMPORTED_MODULE_0__.Capacitor.isNativePlatform()) {
      _capacitor_keyboard__WEBPACK_IMPORTED_MODULE_1__.Keyboard.addListener('keyboardDidHide', medir).catch(() => undefined);
    }
    // Al arrancar el WebView puede tardar en recibir la medida: se revisa unos segundos.
    let veces = 0;
    const arranque = setInterval(() => {
      medir();
      if (++veces >= 20) clearInterval(arranque);
    }, 500);
  }
  medir() {
    if (!this.sonda) return;
    if (window.innerWidth !== this.ancho) {
      // giró la pantalla: la zona segura es otra
      this.ancho = window.innerWidth;
      this.arriba = 0;
    }
    const valor = parseFloat(getComputedStyle(this.sonda).paddingTop) || 0;
    if (valor > this.arriba || this.arriba === 0) {
      this.arriba = Math.max(this.arriba, valor);
      document.documentElement.style.setProperty('--app-zona-arriba', `${this.arriba}px`);
    }
  }
}
_ZonaSeguraService = ZonaSeguraService;
_ZonaSeguraService.ɵfac = function ZonaSeguraService_Factory(t) {
  return new (t || _ZonaSeguraService)(_angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵinject"](_angular_router__WEBPACK_IMPORTED_MODULE_3__.Router));
};
_ZonaSeguraService.ɵprov = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_4__["ɵɵdefineInjectable"]({
  token: _ZonaSeguraService,
  factory: _ZonaSeguraService.ɵfac,
  providedIn: 'root'
});

/***/ }),

/***/ 20548:
/*!***********************************************!*\
  !*** ./src/app/services/utils/StorageKeys.ts ***!
  \***********************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

"use strict";
__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   storageKeys: () => (/* binding */ storageKeys)
/* harmony export */ });
const storageKeys = {
  CODE_ACT: 'codeAct',
  MED_FORM: 'medio_form',
  INFO_APP: 'infoPublicApp',
  UP_NOW: 'noUpdateNow',
  REGISTRO_TUTORIAL: 'registroTutorial',
  USERS_VTS: 'usersVentas',
  USER: {
    KEY: 'key',
    NIP: 'nipc',
    NIP_TEMP: 'nipTemp',
    PERFIL: 'perfil',
    CUENTA: 'cuenta',
    CHATBOX: 'chatbox',
    USER: 'usuario',
    SALDOS: 'saldos_storage',
    PRINTER: 'printerData',
    PRINT: 'printData',
    COUNTER_P: 'countPrinter'
  },
  SIGN_UP: {
    ACCOUNT: 'account',
    EMAIL: 'email',
    INTENTOS_REENVIO: 'intentosReenvio',
    TIME_ACTIVATION: 'time_activation'
  },
  SESSION: {
    SESSION_LIMIT: 'session_limit',
    SESSION_CONFIG: 'session_config',
    SESSION_EXTRA: 'session_extra'
  },
  TIMES: {
    BANCOS: 'CuentasBanco_time',
    BANNERS_TIME: 'banners_storage_time',
    FORMATOS_PAGO: 'formatosPago',
    SALDOS_TIME: 'saldos_storage_time'
  },
  CAT_PAIS: {
    PAIS: 'PaisesTAE',
    PAIS_SELECT: 'countrySelect',
    PROD: 'ProductosTAE_'
  },
  CATALOG: {
    ID_CAT: 'idCat',
    ID_CARRIER: 'idCarr',
    FIELDS: 'fields',
    PRODUCTS: 'ProductosTAE',
    V_PRODUCTS: 'vProductosTAE',
    V_BANCOS: 'vBancos',
    CONFIG: 'config',
    PAISES: 'paises',
    PAIS_SELECTED: 'paisSelected',
    BANKS: 'CuentasBanco',
    BANNERS: 'banners_storage'
  },
  REPORT_BUY: {
    RP_BANCO: 'RP_Banco',
    RP_BOLSA: 'RP_Bolsa',
    RP_TIPO_PAGO: 'RP_TipoPago',
    RP_PASOS: 'RP_Pasos',
    V_PASOS: 'V_PASOS',
    RP_FACTURA: 'RP_Factura',
    RP_IMGREQ: 'RP_imgReq',
    MONTO: 'ammount',
    FOLIO_REQ: 'folioReq',
    FOLIO_ADT: 'folioAdt',
    DATE: 'date1',
    TIME: 'time',
    RP_IMG_BASE64: 'RP_imgBese64',
    IMG_HELP: 'imgAyuda',
    FACTURA_DATA: 'facturaData',
    RP_FORMAS_PAGO: 'RP_FormasPago',
    RP_FORMATO_PAGO: 'RP_FormatoPago'
  },
  REPORTS: {
    DETALLE_COM: 'detalleCompra',
    ULT_REP: 'ultReports',
    TIPO_REP: 'tipoReporte',
    COM_ID: 'FacturaData'
  },
  SALES: {
    TRANSKEY: 'transKey',
    PRODUCT: 'product',
    DATO: 'dato1',
    MONTO: 'monto',
    CARRIER: 'CarrierSelect',
    PROCESS_DATA: 'processData'
  },
  NOTIFICACIONES: {
    NOTIFICATIONS: 'notificacionesAPP',
    NOTIFICATIONS_TIME: 'notificacionesAPP_time'
  },
  TOKEN: {
    ACT_TOKEN: 'act_token',
    TELEFONO: 'tel_token',
    ORIGIN: 'origin_token',
    TIME: 'time_activation',
    INTENTOS: 'intentos_token'
  }
};

/***/ }),

/***/ 31860:
/*!************************************************!*\
  !*** ./src/app/services/utils/common-utils.ts ***!
  \************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

"use strict";
__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   commonUtilsProvider: () => (/* binding */ commonUtilsProvider),
/* harmony export */   textoPlanoAlerta: () => (/* binding */ textoPlanoAlerta)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var _capacitor_community_contacts__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @capacitor-community/contacts */ 51192);
/* harmony import */ var src_environments_environment__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! src/environments/environment */ 45312);
/* harmony import */ var ts_md5__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! ts-md5 */ 96466);
/* harmony import */ var _capacitor_device__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! @capacitor/device */ 67801);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_6__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_7__ = __webpack_require__(/*! @ionic/angular */ 37401);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_8__ = __webpack_require__(/*! @ionic/angular */ 78205);
/* harmony import */ var _ionic_storage__WEBPACK_IMPORTED_MODULE_5__ = __webpack_require__(/*! @ionic/storage */ 60850);

var _commonUtilsProvider;







/**
 * Texto para alertas: Ionic 7 muestra el HTML tal cual, así que <br> (y el cierre de
 * párrafos) pasa a salto de línea y las etiquetas de formato se quitan dejando su texto.
 * Lo demás entre < > ("saldo < 100", "Envía <NIP>") se respeta.
 */
function textoPlanoAlerta(valor) {
  if (valor === null || valor === undefined) return '';
  return String(valor).replace(/<\/?br\b[^<>]*>/gi, '\n').replace(/<\/(p|div|li|h[1-6])\s*>/gi, '\n').replace(/<\/?(b|strong|i|em|u|s|p|div|span|li|ul|ol|h[1-6]|small|font|a|center|hr)(\s[^<>]*)?\/?>/gi, '').trim();
}
class commonUtilsProvider {
  constructor(alertCtrl, navCtrl, storage) {
    this.alertCtrl = alertCtrl;
    this.navCtrl = navCtrl;
    this.storage = storage;
    this.nonWhitespaceRegExp = new RegExp("\\S");
    this.pattern = /^[a-zA-Z0-9]*$/i;
    this.EMAILPATTERN = /^[a-zA-Z0-9_.-]+@[a-zA-Z0-9-]+\.[a-zA-Z0-9-.]{2,}$/;
    this.myregex = /^(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9])(?=.*[$@!*.#=><{}])[A-Za-z\d$@$!%*?&].{1,}$/;
    this.patternNames = /^[a-zA-ZÀ-ÿ\u00f1\u00d1\s]*$/;
    this.patternPhone = /^[0-9]*$/;
    this.patternAmount = /^\d*(?:\.\d{1,2})?$/;
    /**
     * Mostrar mensaje de tipo alert
     * @param title Titulo de alert
     * @param subTitle Subtitulo de alert
     * @param route Ruta a la que se redirige al cerrar el alert
    */
    /** Mensajes de alerta abiertos ahora (título|mensaje), para no apilar la misma alerta. */
    this.alertasAbiertas = new Set();
  }
  /**
   * Funcion para generar secret key
   * @returns Secret key
   */
  generateSecretKey() {
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const dataDevice = yield _capacitor_device__WEBPACK_IMPORTED_MODULE_4__.Device.getId();
      const deviceID = dataDevice.identifier;
      const date = new Date();
      const formattedDate = `${date.getFullYear()}-${(date.getMonth() + 1).toString().padStart(2, '0')}-${date.getDate().toString().padStart(2, '0')}`;
      const key = ts_md5__WEBPACK_IMPORTED_MODULE_3__.Md5.hashStr(deviceID + formattedDate);
      return key;
    })();
  }
  /**
   * Funcion encriptar datos
   * @param data Datos a encriptar
   * @returns Datos encriptados
   */
  encryptData(data) {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const CRYPT_KEY = yield _this.generateSecretKey();
      const ptUtf8 = new TextEncoder().encode(data);
      const pwUtf8 = new TextEncoder().encode(CRYPT_KEY);
      const pwHash = yield window.crypto.subtle.digest('SHA-256', pwUtf8);
      const iv = window.crypto.getRandomValues(new Uint8Array(16));
      const alg = {
        name: 'AES-CBC',
        iv: iv
      };
      const key = yield window.crypto.subtle.importKey('raw', pwHash, alg, false, ['encrypt']);
      const ctBuffer = yield window.crypto.subtle.encrypt(alg, key, ptUtf8);
      const ctArray = new Uint8Array(ctBuffer);
      const ctBase64 = btoa(String.fromCharCode(...ctArray));
      const ivHex = Array.from(iv).map(b => ('00' + b.toString(16)).slice(-2)).join('');
      const encryptedData = ivHex + ctBase64;
      return {
        encryptedData,
        secret: CRYPT_KEY
      };
    })();
  }
  /**
   * Desencriptar datos
   * @param encryptedData Datos encriptados
   * @returns Datos desencriptados
   */
  decryptData(ciphertext) {
    var _this2 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      try {
        var _ciphertext$slice, _ciphertext$slice2;
        const CRYPT_KEY = yield _this2.generateSecretKey();
        const ivHex = (_ciphertext$slice = ciphertext === null || ciphertext === void 0 ? void 0 : ciphertext.slice(0, 32)) !== null && _ciphertext$slice !== void 0 ? _ciphertext$slice : '';
        const ctBase64 = (_ciphertext$slice2 = ciphertext === null || ciphertext === void 0 ? void 0 : ciphertext.slice(32)) !== null && _ciphertext$slice2 !== void 0 ? _ciphertext$slice2 : '';
        // Guard: con entrada malformada, ivHex.match devuelve null y .map reventaba (A2).
        const ivPairs = ivHex.match(/.{1,2}/g);
        if (!ivPairs || ivPairs.length !== 16) {
          throw new Error('IV inválido en el ciphertext');
        }
        const iv = new Uint8Array(ivPairs.map(byte => parseInt(byte, 16)));
        const ctStr = atob(ctBase64);
        const ctArray = new Uint8Array(ctStr.split('').map(c => c.charCodeAt(0)));
        const pwUtf8 = new TextEncoder().encode(CRYPT_KEY);
        const pwHash = yield window.crypto.subtle.digest('SHA-256', pwUtf8);
        const alg = {
          name: 'AES-CBC',
          iv: iv
        };
        const key = yield window.crypto.subtle.importKey('raw', pwHash, alg, false, ['decrypt']);
        const ptBuffer = yield window.crypto.subtle.decrypt(alg, key, ctArray);
        const plaintext = new TextDecoder().decode(ptBuffer);
        return {
          decryptedData: plaintext,
          secret: CRYPT_KEY
        };
      } catch (e) {
        // NOTA (ver MEJORAS.md): esta cripto (AES-CBC sin MAC, clave derivada de
        // deviceID+fecha que cambia a diario) debe migrarse a AES-GCM con clave
        // estable, coordinado con backend. Aquí solo evitamos el crash no manejado.
        return {
          decryptedData: null,
          secret: null,
          error: true
        };
      }
    })();
  }
  mensajeAlert(_x, _x2) {
    var _this3 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (title, subTitle, route = null) {
      const clave = `${title}|${subTitle}`;
      if (_this3.alertasAbiertas.has(clave)) return;
      _this3.alertasAbiertas.add(clave);
      const alerta = yield _this3.alertCtrl.create({
        header: textoPlanoAlerta(title),
        message: textoPlanoAlerta(subTitle),
        backdropDismiss: false,
        buttons: ['Aceptar']
      });
      alerta.present();
      alerta.onDidDismiss().then(() => {
        _this3.alertasAbiertas.delete(clave);
        if (route) _this3.navCtrl.navigateRoot(route);
      });
    }).apply(this, arguments);
  }
  /**
   * Validar campos de reactive forms
   * @param errorsForm Propiedad errors de un formcontrol de un fromgroup
   * @returns Texto en html de acuerdo a la validación
   */
  validarPass(errorsForm) {
    let res = '';
    let valid = true;
    for (const element in errorsForm) {
      if (Object.prototype.hasOwnProperty.call(errorsForm, element)) {
        if (element == "required") res = 'Por favor no dejes este valor en blanco';else if (element == "minlength") res = 'Escribe por lo menos ' + errorsForm[element]['requiredLength'] + ' caracteres.';else if (element == "pattern") {
          res = 'La contraseña debe contener letras minúsculas, mayúsculas, un número y al menos un caracter especial ( $@!*.#= ).';
        }
        valid = false;
      }
    }
    return {
      valid,
      res
    };
  }
  /**
   * Obtener contactos
   * @returns Contactos
   */
  getContacts() {
    var _this4 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      try {
        const check = yield _capacitor_community_contacts__WEBPACK_IMPORTED_MODULE_1__.Contacts.checkPermissions();
        console.log("check permissions:", check.contacts);
        if (check.contacts !== 'granted') {
          const request = yield _capacitor_community_contacts__WEBPACK_IMPORTED_MODULE_1__.Contacts.requestPermissions();
          if (request.contacts === 'denied') {
            _this4.mensajeAlert("Permisos denegados", "No se pueden mostrar contactos");
            return false;
          }
        }
        const options = {
          projection: {
            name: true,
            phones: true,
            image: true
          }
        };
        return yield _capacitor_community_contacts__WEBPACK_IMPORTED_MODULE_1__.Contacts.getContacts(options);
      } catch (error) {
        console.error("Error en getContacts", error);
        const message = error.message || "Error al obtener contactos";
        _this4.mensajeAlert("Error", message);
        return false;
      }
    })();
  }
  /**
   * @description search contacts
   * @param $event datos busqueda
   * @param contacts Array contacts
   * @returns Contactos filtrados
   */
  searchContact($event, contacts) {
    const search = $event.target.value;
    console.log("SEARCH", search);
    if (search.trim() === '') {
      return contacts;
    } else {
      return contacts.filter(contact => {
        var _contact$name, _contact$phone;
        return ((_contact$name = contact.name) !== null && _contact$name !== void 0 ? _contact$name : '').toLowerCase().includes(search.toLowerCase()) || ((_contact$phone = contact.phone) !== null && _contact$phone !== void 0 ? _contact$phone : '').replace(/\D/g, '').includes(search.replace(/\s/g, ''));
      });
    }
  }
  /**
   * @description Validar campos de reactive forms
   * @param errorsForm Propiedad errors de un formcontrol de un fromgroup
   * @param label nombre del campo (opcional)
   * @returns Objeto con validación y mensaje
   */
  validarCampos(errorsForm, label = '') {
    let message = '';
    let valid = true;
    for (const element in errorsForm) {
      if (Object.prototype.hasOwnProperty.call(errorsForm, element)) {
        valid = element ? false : true;
        if (element == 'required') message = 'Este campo es requerido';else if (element == 'minlength') message = 'Escribe por lo menos ' + errorsForm[element]['requiredLength'] + ' caracteres.';else if (element == 'min') message = 'Ingresa un monto minimo de $' + errorsForm[element]['min'];else if (element == 'maxlength') message = 'Escribe sólo ' + errorsForm[element]['requiredLength'] + ' caracteres.';else if (element == 'pattern') {
          message = label ? `Ingresa un ${label} válido.` : 'Información inválida.';
        } else if (element == 'email') message = 'Correo electrónico inválido.';
      }
    }
    return {
      valid,
      message
    };
  }
  /**
   * Funcion para serializar los parametros de un objeto
   * @param obj Objeto a serializar
   */
  serializeParams(params) {
    return Object.keys(params).map(key => encodeURIComponent(key) + '=' + encodeURIComponent(params[key])).join('&');
  }
  buildQueryParams(paramsObj) {
    const params = new URLSearchParams();
    for (const key in paramsObj) {
      if (paramsObj[key]) {
        params.append(key, paramsObj[key]);
      }
    }
    return params.toString();
  }
  /**
   * Funcion para validar si la fecha es mayor a la fecha actual
   * @param date Fecha a comparar
   * @param hora Hora a comparar
   * @param withTime Indica si se debe validar con hora
   * @returns {boolean} true si la fecha es mayor a la fecha actual, false si no
   */
  validAfterToday(date, hora = '', withTime = false) {
    const today = new Date();
    const [year, month, day] = date.split('-').map(part => parseInt(part));
    let dateI;
    if (withTime && hora !== '') {
      const [hour, minute] = hora.split(':').map(part => parseInt(part));
      dateI = new Date(year, month - 1, day, hour, minute);
    } else dateI = new Date(year, month - 1, day);
    console.log('today', today);
    console.log('dateI', dateI);
    if (withTime) {
      if (dateI < today) {
        this.mensajeAlert('Error', 'La fecha y hora no puede ser menor a la fecha actual');
        return false;
      }
    } else {
      const isPastDate = dateI < new Date(today.getFullYear(), today.getMonth(), today.getDate());
      if (isPastDate) {
        this.mensajeAlert('Error', 'La fecha no puede ser menor o igual a la fecha actual');
        return false;
      }
    }
    return true;
  }
  /**
   * Funcion para validar el rango de fechas
   * @param dateInit Fecha inicial
   * @param dateEnd Fecha final
   * @returns {boolean} true si el rango es valido, false si no lo es
  */
  validRangDates(dateInit, dateEnd) {
    const dateI = new Date(dateInit);
    const dateE = new Date(dateEnd);
    const diff = Math.abs(dateE.getTime() - dateI.getTime());
    const diffDays = Math.ceil(diff / (1000 * 60 * 60 * 24));
    if (diffDays > 365) {
      // Valida rango de fechas no sea mayor a un año
      this.mensajeAlert('Error', 'El rango entre ambas fechas no puede ser superior a un año');
      return false;
    }
    return true;
  }
  /**
   * Funcion para subir archivos al servidor
   * @param image Imagen a subir
   * @param ext Extension del archivo
   * @param tipo Folder donde se guardara el archivo
   * @param nameFile Nombre del archivo
   * @param fullPath Indica si se debe regresar la ruta completa
   */
  uploadFile(_x3, _x4, _x5, _x6) {
    var _this5 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* (image, ext, tipo, nameFile, fullPath = false) {
      try {
        const [key, nip] = yield Promise.all([_this5.storage.get('key'), _this5.storage.get('nipc')]);
        const formData = new FormData();
        formData.append('key', key);
        formData.append('nip', nip);
        formData.append('tipo', tipo);
        formData.append('ext', ext);
        const blob = yield _this5.dataURItoBlob(image);
        formData.append('fileUpload', blob, `${nameFile}.${ext}`);
        // [seguridad] eliminado volcado completo del FormData (incluía nip/credenciales)
        const apiUrl = src_environments_environment__WEBPACK_IMPORTED_MODULE_2__.environment.API_URL;
        // fetch() no tiene timeout por defecto: si el server no responde, el
        // spinner queda "infinito". Abortamos a los 60s para fallar con mensaje.
        const ctrl = new AbortController();
        const to = setTimeout(() => ctrl.abort(), 60000);
        let result;
        try {
          result = yield fetch(apiUrl + 'CargarArchivo', {
            method: 'POST',
            body: formData,
            signal: ctrl.signal
          });
        } catch (e) {
          if ((e === null || e === void 0 ? void 0 : e.name) === 'AbortError') throw new Error('El servidor tardó demasiado en responder al subir el comprobante (60s). Revisa tu conexión e intenta de nuevo.');
          throw e;
        } finally {
          clearTimeout(to);
        }
        if (!result.ok) throw new Error(`Server error: ${result.status}`);
        const responseData = yield result.text();
        if (!responseData) throw new Error('La respuesta del servidor está vacía.');
        const datos = JSON.parse(responseData);
        console.log('Datos de la carga:', datos);
        if (datos.success) {
          console.log("La Ruta es: ", datos.path);
          if (fullPath) return datos.FullURL;
          return datos.path;
        } else {
          const message = datos.descripcion || datos.data || 'Error al cargar archivo';
          _this5.mensajeAlert('Error', message);
          return false;
        }
        ;
      } catch (error) {
        console.error('Error en la carga:' + nameFile, error);
        _this5.alertError(error);
        return false;
      }
    }).apply(this, arguments);
  }
  // Función para convertir base64 a Blob
  dataURItoBlob(dataURI) {
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      if (!dataURI || typeof dataURI !== 'string') {
        throw new Error('Input is not a valid Data URI.');
      }
      const matches = dataURI.match(/^data:([a-zA-Z0-9-+/]+);base64,(.+)$/);
      if (!matches) {
        throw new Error('Invalid Data URI format');
      }
      const mimeString = matches[1];
      const byteString = atob(matches[2]);
      const ab = new ArrayBuffer(byteString.length);
      const ia = new Uint8Array(ab);
      for (let i = 0; i < byteString.length; i++) {
        ia[i] = byteString.charCodeAt(i);
      }
      return new Blob([ab], {
        type: mimeString
      });
    })();
  }
  alertError(error) {
    var _this6 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      let text = 'No se pudo completar la operación.';
      if (error !== null && error !== void 0 && error['message']) text = error['message'];else {
        if (error !== null && error !== void 0 && error.error && error.message) {
          text = 'Error ' + error.error + ': ' + error.message;
        }
      }
      _this6.mensajeAlert('Ups... ocurrió un error', text);
    })();
  }
  cambiarCuenta() {
    var _this7 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      const confirm = yield _this7.alertCtrl.create({
        header: 'Cambiar de cuenta',
        message: '¿Está seguro de que desea cambiar de cuenta? Esta acción eliminará todos los datos asociados de la cuenta actual en su dispositivo.',
        buttons: [{
          text: 'Cancelar',
          role: 'cancel'
        }, {
          text: 'Cambiar de cuenta',
          role: 'destructive',
          handler: function () {
            var _ref = (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
              yield _this7.storage.forEach((value, key) => {
                if (!(key == 'printerData' || key == 'ProductosTAE' || key == 'vBancos' || key == 'RP_FormatoPago' || key == 'RP_FormasPago' || key == 'biometric')) {
                  _this7.storage.remove(key);
                }
              });
              _this7.navCtrl.navigateRoot('/home', {
                animated: true,
                animationDirection: 'forward'
              });
            });
            return function handler() {
              return _ref.apply(this, arguments);
            };
          }()
        }]
      });
      confirm.present();
    })();
  }
  /**
   * Funcion para truncar decimales
   * @param value Valor a truncar
   * @param decimals Cantidad de decimales a truncar
   * @returns Valor truncado
   */
  truncateDecimals(value, decimals) {
    const numStr = value.toString().replace(/,/g, '');
    const [integerPart, decimalPart = ''] = numStr.split('.');
    const truncatedDecimals = decimalPart.substring(0, decimals);
    return `${integerPart}.${truncatedDecimals}`;
  }
}
_commonUtilsProvider = commonUtilsProvider;
_commonUtilsProvider.ɵfac = function commonUtilsProvider_Factory(t) {
  return new (t || _commonUtilsProvider)(_angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵinject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_7__.AlertController), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵinject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_8__.NavController), _angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵinject"](_ionic_storage__WEBPACK_IMPORTED_MODULE_5__.Storage));
};
_commonUtilsProvider.ɵprov = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_6__["ɵɵdefineInjectable"]({
  token: _commonUtilsProvider,
  factory: _commonUtilsProvider.ɵfac
});

/***/ }),

/***/ 37760:
/*!**************************************************!*\
  !*** ./src/app/services/utils/logger.service.ts ***!
  \**************************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

"use strict";
__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   LoggerService: () => (/* binding */ LoggerService)
/* harmony export */ });
/* harmony import */ var src_environments_environment__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! src/environments/environment */ 45312);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @angular/core */ 37580);
var _LoggerService;


/**
 * LoggerService — logging centralizado y DESACTIVABLE en producción.
 *
 * Reemplaza los ~400-600 `console.log` directos del código, varios de los cuales
 * filtran PII/credenciales (KEY+NIP, tokens, FormData). En producción
 * (`ENV.production === true`) solo se emiten errores; el resto se silencia.
 *
 * Uso:  constructor(private log: LoggerService) {}
 *       this.log.debug('mensaje', data);   // solo en dev
 *       this.log.error('falló X', err);    // siempre
 *
 * NUNCA loguear credenciales/NIP/tokens aunque sea en dev.
 */
class LoggerService {
  constructor() {
    this.enabled = !src_environments_environment__WEBPACK_IMPORTED_MODULE_0__.environment.production;
  }
  debug(...args) {
    if (this.enabled) {
      console.log(...args);
    }
  }
  info(...args) {
    if (this.enabled) {
      console.info(...args);
    }
  }
  warn(...args) {
    if (this.enabled) {
      console.warn(...args);
    }
  }
  /** Los errores se reportan siempre (idealmente enchufar Crashlytics aquí). */
  error(...args) {
    console.error(...args);
  }
}
_LoggerService = LoggerService;
_LoggerService.ɵfac = function LoggerService_Factory(t) {
  return new (t || _LoggerService)();
};
_LoggerService.ɵprov = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_1__["ɵɵdefineInjectable"]({
  token: _LoggerService,
  factory: _LoggerService.ɵfac,
  providedIn: 'root'
});

/***/ }),

/***/ 13562:
/*!****************************************!*\
  !*** ./src/app/services/utils/menu.ts ***!
  \****************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

"use strict";
__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   MenuProvider: () => (/* binding */ MenuProvider)
/* harmony export */ });
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _ionic_storage__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! @ionic/storage */ 60850);
/* harmony import */ var _ionic_angular__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! @ionic/angular */ 37401);
/* harmony import */ var _auth_service_events_service__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ../auth-service/events.service */ 97570);
/* harmony import */ var src_app_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! src/app/services/auth-service/auth-service */ 74154);
var _MenuProvider;





class MenuProvider {
  constructor(storage, menuCtrl, events, authService) {
    this.storage = storage;
    this.menuCtrl = menuCtrl;
    this.events = events;
    this.authService = authService;
  }
  /**
   * Mostrar el menú con los parámetros necesarios
   * @param logoevent Imagen predeterminada cuando no existe una imagen ya guardada en el storage
   */
  showMenu() {
    this.storage.get("cuenta").then(cuenta => {
      this.events.cuenta$.next(cuenta);
      this.storage.get("saldos_storage").then(saldos => {
        let hiddenbag = false;
        let saldoTAE = "...";
        let saldoSERV = "...";
        if (saldos) {
          saldoTAE = saldos["tae"]["Saldo"]; // Cargar saldo recargas
          if (saldos["serv"]) {
            saldoSERV = saldos["serv"]["Saldo"]; // Cargar saldo servicios
          }
          hiddenbag = true;
        }
        this.events.accountData$.next({
          saldoTAE: saldoTAE,
          saldoSERV: saldoSERV,
          hiddenbag: hiddenbag
        });
      }, error => {
        console.log("Error account", error);
      });
    });
    this.storage.get("usuario").then(usuario => {
      this.events.usuario$.next(usuario);
    });
    this.storage.get("perfil").then(perfil => {
      this.events.perfil$.next(perfil);
    });
    this.storage.get("config").then(config => {
      this.events.config$.next(config);
    });
    this.menuCtrl.open();
    this.authService.checkSession(true);
  }
}
_MenuProvider = MenuProvider;
_MenuProvider.ɵfac = function MenuProvider_Factory(t) {
  return new (t || _MenuProvider)(_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵinject"](_ionic_storage__WEBPACK_IMPORTED_MODULE_0__.Storage), _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵinject"](_ionic_angular__WEBPACK_IMPORTED_MODULE_4__.MenuController), _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵinject"](_auth_service_events_service__WEBPACK_IMPORTED_MODULE_1__.EventsService), _angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵinject"](src_app_services_auth_service_auth_service__WEBPACK_IMPORTED_MODULE_2__.AuthService));
};
_MenuProvider.ɵprov = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_3__["ɵɵdefineInjectable"]({
  token: _MenuProvider,
  factory: _MenuProvider.ɵfac
});

/***/ }),

/***/ 11372:
/*!*******************************************!*\
  !*** ./src/app/services/utils/storage.ts ***!
  \*******************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

"use strict";
__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   StorageProvider: () => (/* binding */ StorageProvider)
/* harmony export */ });
/* harmony import */ var _home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! ./node_modules/@babel/runtime/helpers/esm/asyncToGenerator.js */ 89204);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _ionic_storage__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! @ionic/storage */ 60850);

var _StorageProvider;


class StorageProvider {
  /**
   * Class to handle localstorage operations from a singleton instance
   * @param { storage } storage: Localstorage initializator
   */
  constructor(storage) {
    this.storage = storage;
  }
  /**
   * Method to set data into local storage
   * @param {String} key: Key of the object
   * @param data: Data to save
   * @public
   * @return true or false
   */
  setData(key, data) {
    var _this = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      try {
        yield _this.storage.set(key, data);
        return true;
      } catch (err) {
        return false;
      }
    })();
  }
  /**
   * Method to get data from localstorage
   * @param {String} key: Key of the object
   * @public
   * @return an object with the data or null
   */
  getData(key) {
    var _this2 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      try {
        return yield _this2.storage.get(key);
      } catch (error) {
        return false;
      }
    })();
  }
  /**
   * Method to remove data from localstorage
   * @param {String} key: Key of the object
   * @public
   * @return boolean
   */
  removeData(key) {
    var _this3 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      try {
        yield _this3.storage.remove(key);
        return true;
      } catch (error) {
        return false;
      }
    })();
  }
  /**
   * Method to clear localstorage
   * @public
   * @return true or false
   */
  clear() {
    var _this4 = this;
    return (0,_home_devoscar_gitlab_runner_builds_J2FOL54jw_0_webapps_siprel_ionic_legacy_node_modules_babel_runtime_helpers_esm_asyncToGenerator_js__WEBPACK_IMPORTED_MODULE_0__["default"])(function* () {
      try {
        yield _this4.storage.clear();
        return true;
      } catch (error) {
        return false;
      }
    })();
  }
}
_StorageProvider = StorageProvider;
_StorageProvider.ɵfac = function StorageProvider_Factory(t) {
  return new (t || _StorageProvider)(_angular_core__WEBPACK_IMPORTED_MODULE_2__["ɵɵinject"](_ionic_storage__WEBPACK_IMPORTED_MODULE_1__.Storage));
};
_StorageProvider.ɵprov = /*@__PURE__*/_angular_core__WEBPACK_IMPORTED_MODULE_2__["ɵɵdefineInjectable"]({
  token: _StorageProvider,
  factory: _StorageProvider.ɵfac,
  providedIn: 'root'
});

/***/ }),

/***/ 45312:
/*!*****************************************!*\
  !*** ./src/environments/environment.ts ***!
  \*****************************************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

"use strict";
__webpack_require__.r(__webpack_exports__);
/* harmony export */ __webpack_require__.d(__webpack_exports__, {
/* harmony export */   environment: () => (/* binding */ environment)
/* harmony export */ });
const environment = {
  production: true,
  VERSION: '6.1.19',
  //Taecel
  APPLICATION: 'taecel',
  TURNSTILE_ID: '0x4AAAAAACjflw_LLpCNwv1_',
  // production
  API_NEW_URL_: 'https://api.taecel.com/NewApi/',
  API_URL: 'https://api.taecel.com/api/',
  APP_CHECK: {
    ACTIVO: true,
    DEBUG: false
  },
  // testing
  // API_NEW_URL_: 'http://taecel.test.ws/NewApi/',
  // API_URL: 'http://taecel.test.ws/api/',
  // development
  //API_NEW_URL_: 'http://taecel.local.ws/app/NewApi/',
  //API_URL: 'http://taecel.local.ws/app/api/',
  // development movil
  // API_NEW_URL_: 'http://192.168.2.26/app/NewApi/',
  // API_URL: 'http://192.168.2.26/app/api/',
  MONEDA: 'MXN',
  APPLE_ID: '1522379159',
  FB_APP_ID: '275488102084836',
  ANDROID_ID: 'com.app.mobile.taecel',
  AVISO_PRIVACIDAD: "https://taecel.com/portal/aviso-de-privacidad-de-manejo-de-datos-personales",
  VIA: '14',
  CDN_SERVER: "https://cdn.desiteg.com/",
  CDN_LOGOS: "https://cdn.pagomex.com/tae/",
  ICONSNEW: {
    recharge: 'assets/icon/menuN/rechargeIcon.png',
    services: 'assets/icon/menuN/services.png',
    servicios: 'assets/icon/menuN/servicios.png',
    reportascompra: 'assets/icon/menuN/compras.png',
    sale_report: 'assets/icon/menuN/ventas.png',
    purchase_report: 'assets/icon/menuN/consultar-compras.png',
    bank_accounts: 'assets/icon/menuN/donde-depositar.png',
    contactos: 'assets/icon/menuN/contactos.png',
    gift_card: 'assets/icon/menuN/gift_card.png',
    language: "assets/icon/menuN/idioma.png"
  },
  // Chat en línea (Chatwoot). Bandeja «App SIPREL/TAECEL» (#46, cuenta 2), la misma que SIPREL.
  // chat.taecel.com es el mismo servidor de Chatwoot que chat.desiteg.com, con el dominio de la marca.
  CHATWOOT: {
    BASE_URL: 'https://chat.taecel.com',
    WEBSITE_TOKEN: '5ShBVMkHXqDmBAnRUgHbMLuN',
    MARCA: 'TAECEL'
  }
};

/***/ }),

/***/ 84429:
/*!*********************!*\
  !*** ./src/main.ts ***!
  \*********************/
/***/ ((__unused_webpack_module, __webpack_exports__, __webpack_require__) => {

"use strict";
__webpack_require__.r(__webpack_exports__);
/* harmony import */ var _angular_platform_browser__WEBPACK_IMPORTED_MODULE_4__ = __webpack_require__(/*! @angular/platform-browser */ 80436);
/* harmony import */ var _angular_core__WEBPACK_IMPORTED_MODULE_3__ = __webpack_require__(/*! @angular/core */ 37580);
/* harmony import */ var _capacitor_core__WEBPACK_IMPORTED_MODULE_0__ = __webpack_require__(/*! @capacitor/core */ 14070);
/* harmony import */ var _app_app_module__WEBPACK_IMPORTED_MODULE_1__ = __webpack_require__(/*! ./app/app.module */ 50635);
/* harmony import */ var _environments_environment__WEBPACK_IMPORTED_MODULE_2__ = __webpack_require__(/*! ./environments/environment */ 45312);





if (_environments_environment__WEBPACK_IMPORTED_MODULE_2__.environment.production) {
  (0,_angular_core__WEBPACK_IMPORTED_MODULE_3__.enableProdMode)();
  // En la app instalada se apaga la consola: muchos logs llevan la key, el NIP o datos fiscales
  // y en Android acaban en logcat (SEC-05/06 de SECURITY-AUDIT.md). warn y error se quedan para
  // diagnosticar fallas; en el navegador (ionic serve) se conserva todo.
  if (_capacitor_core__WEBPACK_IMPORTED_MODULE_0__.Capacitor.isNativePlatform()) {
    const nada = () => {};
    console.log = nada;
    console.info = nada;
    console.debug = nada;
    console.trace = nada;
  }
}
_angular_platform_browser__WEBPACK_IMPORTED_MODULE_4__.platformBrowser().bootstrapModule(_app_app_module__WEBPACK_IMPORTED_MODULE_1__.AppModule).catch(err => console.error(err));

/***/ }),

/***/ 88996:
/*!******************************************************************************************************************************************!*\
  !*** ./node_modules/@ionic/core/dist/esm/ lazy ^\.\/.*\.entry\.js$ include: \.entry\.js$ exclude: \.system\.entry\.js$ namespace object ***!
  \******************************************************************************************************************************************/
/***/ ((module, __unused_webpack_exports, __webpack_require__) => {

var map = {
	"./ion-accordion_2.entry.js": [
		37518,
		"common",
		"node_modules_ionic_core_dist_esm_ion-accordion_2_entry_js"
	],
	"./ion-action-sheet.entry.js": [
		41981,
		"common",
		"node_modules_ionic_core_dist_esm_ion-action-sheet_entry_js"
	],
	"./ion-alert.entry.js": [
		71603,
		"common",
		"node_modules_ionic_core_dist_esm_ion-alert_entry_js"
	],
	"./ion-app_8.entry.js": [
		82273,
		"common",
		"node_modules_ionic_core_dist_esm_ion-app_8_entry_js"
	],
	"./ion-avatar_3.entry.js": [
		19642,
		"node_modules_ionic_core_dist_esm_ion-avatar_3_entry_js"
	],
	"./ion-back-button.entry.js": [
		32095,
		"common",
		"node_modules_ionic_core_dist_esm_ion-back-button_entry_js"
	],
	"./ion-backdrop.entry.js": [
		72335,
		"node_modules_ionic_core_dist_esm_ion-backdrop_entry_js"
	],
	"./ion-breadcrumb_2.entry.js": [
		78221,
		"common",
		"node_modules_ionic_core_dist_esm_ion-breadcrumb_2_entry_js"
	],
	"./ion-button_2.entry.js": [
		47184,
		"node_modules_ionic_core_dist_esm_ion-button_2_entry_js"
	],
	"./ion-card_5.entry.js": [
		38759,
		"node_modules_ionic_core_dist_esm_ion-card_5_entry_js"
	],
	"./ion-checkbox.entry.js": [
		24248,
		"node_modules_ionic_core_dist_esm_ion-checkbox_entry_js"
	],
	"./ion-chip.entry.js": [
		69863,
		"node_modules_ionic_core_dist_esm_ion-chip_entry_js"
	],
	"./ion-col_3.entry.js": [
		51769,
		"node_modules_ionic_core_dist_esm_ion-col_3_entry_js"
	],
	"./ion-datetime-button.entry.js": [
		2569,
		"default-node_modules_ionic_core_dist_esm_data-bb424ba8_js",
		"node_modules_ionic_core_dist_esm_ion-datetime-button_entry_js"
	],
	"./ion-datetime_3.entry.js": [
		76534,
		"default-node_modules_ionic_core_dist_esm_data-bb424ba8_js",
		"common",
		"node_modules_ionic_core_dist_esm_ion-datetime_3_entry_js"
	],
	"./ion-fab_3.entry.js": [
		25458,
		"common",
		"node_modules_ionic_core_dist_esm_ion-fab_3_entry_js"
	],
	"./ion-img.entry.js": [
		70654,
		"node_modules_ionic_core_dist_esm_ion-img_entry_js"
	],
	"./ion-infinite-scroll_2.entry.js": [
		36034,
		"common",
		"node_modules_ionic_core_dist_esm_ion-infinite-scroll_2_entry_js"
	],
	"./ion-input.entry.js": [
		20761,
		"default-node_modules_ionic_core_dist_esm_form-controller-21dd62b1_js-node_modules_ionic_core_-a176d1",
		"common",
		"node_modules_ionic_core_dist_esm_ion-input_entry_js"
	],
	"./ion-item-option_3.entry.js": [
		6492,
		"common",
		"node_modules_ionic_core_dist_esm_ion-item-option_3_entry_js"
	],
	"./ion-item_8.entry.js": [
		29557,
		"common",
		"node_modules_ionic_core_dist_esm_ion-item_8_entry_js"
	],
	"./ion-loading.entry.js": [
		68353,
		"common",
		"node_modules_ionic_core_dist_esm_ion-loading_entry_js"
	],
	"./ion-menu_3.entry.js": [
		51024,
		"common",
		"node_modules_ionic_core_dist_esm_ion-menu_3_entry_js"
	],
	"./ion-modal.entry.js": [
		29160,
		"common",
		"node_modules_ionic_core_dist_esm_ion-modal_entry_js"
	],
	"./ion-nav_2.entry.js": [
		60393,
		"node_modules_ionic_core_dist_esm_ion-nav_2_entry_js"
	],
	"./ion-picker-column-internal.entry.js": [
		23970,
		"common",
		"node_modules_ionic_core_dist_esm_ion-picker-column-internal_entry_js"
	],
	"./ion-picker-internal.entry.js": [
		20437,
		"node_modules_ionic_core_dist_esm_ion-picker-internal_entry_js"
	],
	"./ion-popover.entry.js": [
		16772,
		"common",
		"node_modules_ionic_core_dist_esm_ion-popover_entry_js"
	],
	"./ion-progress-bar.entry.js": [
		34810,
		"node_modules_ionic_core_dist_esm_ion-progress-bar_entry_js"
	],
	"./ion-radio_2.entry.js": [
		14639,
		"common",
		"node_modules_ionic_core_dist_esm_ion-radio_2_entry_js"
	],
	"./ion-range.entry.js": [
		90628,
		"common",
		"node_modules_ionic_core_dist_esm_ion-range_entry_js"
	],
	"./ion-refresher_2.entry.js": [
		10852,
		"common",
		"node_modules_ionic_core_dist_esm_ion-refresher_2_entry_js"
	],
	"./ion-reorder_2.entry.js": [
		61479,
		"common",
		"node_modules_ionic_core_dist_esm_ion-reorder_2_entry_js"
	],
	"./ion-ripple-effect.entry.js": [
		24065,
		"node_modules_ionic_core_dist_esm_ion-ripple-effect_entry_js"
	],
	"./ion-route_4.entry.js": [
		57971,
		"node_modules_ionic_core_dist_esm_ion-route_4_entry_js"
	],
	"./ion-searchbar.entry.js": [
		93184,
		"common",
		"node_modules_ionic_core_dist_esm_ion-searchbar_entry_js"
	],
	"./ion-segment_2.entry.js": [
		469,
		"common",
		"node_modules_ionic_core_dist_esm_ion-segment_2_entry_js"
	],
	"./ion-select_3.entry.js": [
		78471,
		"common",
		"node_modules_ionic_core_dist_esm_ion-select_3_entry_js"
	],
	"./ion-spinner.entry.js": [
		40388,
		"common",
		"node_modules_ionic_core_dist_esm_ion-spinner_entry_js"
	],
	"./ion-split-pane.entry.js": [
		42392,
		"node_modules_ionic_core_dist_esm_ion-split-pane_entry_js"
	],
	"./ion-tab-bar_2.entry.js": [
		36059,
		"common",
		"node_modules_ionic_core_dist_esm_ion-tab-bar_2_entry_js"
	],
	"./ion-tab_2.entry.js": [
		5427,
		"node_modules_ionic_core_dist_esm_ion-tab_2_entry_js"
	],
	"./ion-text.entry.js": [
		50198,
		"node_modules_ionic_core_dist_esm_ion-text_entry_js"
	],
	"./ion-textarea.entry.js": [
		1735,
		"default-node_modules_ionic_core_dist_esm_form-controller-21dd62b1_js-node_modules_ionic_core_-a176d1",
		"node_modules_ionic_core_dist_esm_ion-textarea_entry_js"
	],
	"./ion-toast.entry.js": [
		7510,
		"common",
		"node_modules_ionic_core_dist_esm_ion-toast_entry_js"
	],
	"./ion-toggle.entry.js": [
		45297,
		"common",
		"node_modules_ionic_core_dist_esm_ion-toggle_entry_js"
	]
};
function webpackAsyncContext(req) {
	if(!__webpack_require__.o(map, req)) {
		return Promise.resolve().then(() => {
			var e = new Error("Cannot find module '" + req + "'");
			e.code = 'MODULE_NOT_FOUND';
			throw e;
		});
	}

	var ids = map[req], id = ids[0];
	return Promise.all(ids.slice(1).map(__webpack_require__.e)).then(() => {
		return __webpack_require__(id);
	});
}
webpackAsyncContext.keys = () => (Object.keys(map));
webpackAsyncContext.id = 88996;
module.exports = webpackAsyncContext;

/***/ }),

/***/ 54140:
/*!************************************************************************************************************************************************************!*\
  !*** ./node_modules/@stencil/core/internal/client/ lazy ^\.\/.*\.entry\.js.*$ include: \.entry\.js$ exclude: \.system\.entry\.js$ strict namespace object ***!
  \************************************************************************************************************************************************************/
/***/ ((module) => {

function webpackEmptyAsyncContext(req) {
	// Here Promise.resolve().then() is used instead of new Promise() to prevent
	// uncaught exception popping up in devtools
	return Promise.resolve().then(() => {
		var e = new Error("Cannot find module '" + req + "'");
		e.code = 'MODULE_NOT_FOUND';
		throw e;
	});
}
webpackEmptyAsyncContext.keys = () => ([]);
webpackEmptyAsyncContext.resolve = webpackEmptyAsyncContext;
webpackEmptyAsyncContext.id = 54140;
module.exports = webpackEmptyAsyncContext;

/***/ })

},
/******/ __webpack_require__ => { // webpackRuntimeModules
/******/ var __webpack_exec__ = (moduleId) => (__webpack_require__(__webpack_require__.s = moduleId))
/******/ __webpack_require__.O(0, ["vendor"], () => (__webpack_exec__(84429)));
/******/ var __webpack_exports__ = __webpack_require__.O();
/******/ }
]);
//# sourceMappingURL=main.js.map