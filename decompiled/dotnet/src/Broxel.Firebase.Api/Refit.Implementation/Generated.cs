using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Diagnostics;
using System.Diagnostics.CodeAnalysis;
using System.Net.Http;
using System.Reflection;
using System.Runtime.CompilerServices;
using System.Threading.Tasks;
using Broxel.Firebase.Api.Services.Interfaces;
using Broxel.Firebase.ApiRefitInternalGenerated;
using Broxel.Firebase.Models.Api.Requests;

namespace Refit.Implementation;

[ExcludeFromCodeCoverage]
[DebuggerNonUserCode]
[Preserve]
[Obfuscation(Exclude = true)]
[EditorBrowsable(EditorBrowsableState.Never)]
internal static class Generated
{
	[ExcludeFromCodeCoverage]
	[DebuggerNonUserCode]
	[Preserve]
	[Obfuscation(Exclude = true)]
	[EditorBrowsable(EditorBrowsableState.Never)]
	private class BroxelFirebaseApiServicesInterfacesINotificationPushApi : INotificationPushApi
	{
		private readonly IRequestBuilder requestBuilder;

		private static readonly Type[] ______typeParameters = new Type[2]
		{
			typeof(RegisterDeviceRequest),
			typeof(IDictionary<string, string>)
		};

		private static readonly Type[] ______typeParameters0 = new Type[2]
		{
			typeof(RegisterDeviceRequest),
			typeof(IDictionary<string, string>)
		};

		public HttpClient Client { get; }

		public BroxelFirebaseApiServicesInterfacesINotificationPushApi(HttpClient client, IRequestBuilder requestBuilder)
		{
			Client = client;
			this.requestBuilder = requestBuilder;
		}

		public async Task RegisterDeviceAsync(RegisterDeviceRequest request, IDictionary<string, string>? dynamicHeaders)
		{
			object[] array = new object[2] { request, dynamicHeaders };
			await ((Task)requestBuilder.BuildRestResultFuncForMethod("RegisterDeviceAsync", ______typeParameters)(Client, array)).ConfigureAwait(false);
		}

		async Task INotificationPushApi.RegisterDeviceAsync(RegisterDeviceRequest request, IDictionary<string, string>? dynamicHeaders)
		{
			object[] array = new object[2] { request, dynamicHeaders };
			await ((Task)requestBuilder.BuildRestResultFuncForMethod("RegisterDeviceAsync", ______typeParameters0)(Client, array)).ConfigureAwait(false);
		}
	}

	[ModuleInitializer]
	[DynamicDependency(DynamicallyAccessedMemberTypes.All, typeof(Generated))]
	public static void Initialize()
	{
	}
}
