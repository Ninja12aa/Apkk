using System.Net.Http;
using System.Text.Json;
using System.Text.Json.Serialization;
using Refit;

namespace Broxel.Firebase.Api.Extensions;

public static class RefitExtensions
{
	public static T For<T>(string hostUrl)
	{
		return RestService.For<T>(hostUrl, GetSystemTextJsonRefitSettings());
	}

	public static T For<T>(HttpClient client)
	{
		return RestService.For<T>(client, GetSystemTextJsonRefitSettings());
	}

	public static RefitSettings GetSystemTextJsonRefitSettings()
	{
		return new RefitSettings(new SystemTextJsonContentSerializer(new JsonSerializerOptions
		{
			DefaultIgnoreCondition = JsonIgnoreCondition.WhenWritingNull,
			PropertyNamingPolicy = new PascalCaseNamingPolicy()
		}))
		{
			CollectionFormat = CollectionFormat.Multi
		};
	}
}
