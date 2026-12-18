using System;
using System.Collections.Generic;
using System.Threading;
using System.Threading.Tasks;
using Broxel.Firebase.Api.Services.Base;
using Broxel.Firebase.Api.Services.Implementations;
using Broxel.Firebase.Api.Services.Interfaces;
using Broxel.Firebase.Models.Module;
using Fusillade;
using Microsoft.Extensions.DependencyInjection;

namespace Broxel.Firebase.Api.Extensions;

public static class BroxelFirebaseApiExtensions
{
	public static IServiceCollection UseBroxelFirebaseApi(this IServiceCollection services, Func<BroxelFirebaseOptions> options, Func<BroxelFirebaseOptions, IDictionary<string, Func<CancellationToken, Task<string?>>>?> getDefaultHeadersFactories, bool isMobile = true)
	{
		BroxelFirebaseOptions broxelFirebaseOptions = options();
		if (isMobile)
		{
			services.AddSingleton<NotificationPushApiService>();
		}
		else
		{
			services.AddScoped<WebNotificationPushApiService>();
		}
		INotificationPushApi refitNotificationPushApi = RefitExtensions.For<INotificationPushApi>(BaseApiService.GetApi(new Uri(broxelFirebaseOptions.BaseUrl), Priority.UserInitiated, getDefaultHeadersFactories(broxelFirebaseOptions)));
		if (isMobile)
		{
			services.AddSingleton(refitNotificationPushApi);
		}
		else
		{
			services.AddScoped((IServiceProvider _) => refitNotificationPushApi);
		}
		return services;
	}
}
