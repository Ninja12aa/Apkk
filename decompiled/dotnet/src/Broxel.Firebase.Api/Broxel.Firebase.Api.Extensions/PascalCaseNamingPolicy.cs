using System;
using System.Text.Json;

namespace Broxel.Firebase.Api.Extensions;

public class PascalCaseNamingPolicy : JsonNamingPolicy
{
	public override string ConvertName(string name)
	{
		return string.Concat(name.AsSpan(0, 1).ToString().ToUpper(), name.AsSpan(1));
	}
}
