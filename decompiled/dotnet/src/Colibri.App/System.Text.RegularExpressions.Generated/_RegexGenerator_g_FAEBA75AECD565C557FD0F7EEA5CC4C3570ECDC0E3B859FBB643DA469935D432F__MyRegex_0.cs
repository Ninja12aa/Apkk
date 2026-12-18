using System.CodeDom.Compiler;

namespace System.Text.RegularExpressions.Generated;

[GeneratedCode("System.Text.RegularExpressions.Generator", "10.0.14.32716")]
internal sealed class _003CRegexGenerator_g_003EFAEBA75AECD565C557FD0F7EEA5CC4C3570ECDC0E3B859FBB643DA469935D432F__MyRegex_0 : Regex
{
	private sealed class RunnerFactory : RegexRunnerFactory
	{
		private sealed class Runner : RegexRunner
		{
			protected override void Scan(ReadOnlySpan<char> inputSpan)
			{
				if (TryFindNextPossibleStartingPosition(inputSpan))
				{
					int num = runtextpos;
					Capture(0, num, runtextpos = num + 1);
				}
			}

			private bool TryFindNextPossibleStartingPosition(ReadOnlySpan<char> inputSpan)
			{
				int num = runtextpos;
				if ((uint)num < (uint)inputSpan.Length)
				{
					int num2 = inputSpan.Slice(num).IndexOfAnyExcept(_003CRegexGenerator_g_003EFAEBA75AECD565C557FD0F7EEA5CC4C3570ECDC0E3B859FBB643DA469935D432F__Utilities.s_asciiLettersAndDigits);
					if (num2 >= 0)
					{
						runtextpos = num + num2;
						return true;
					}
				}
				runtextpos = inputSpan.Length;
				return false;
			}
		}

		protected override RegexRunner CreateInstance()
		{
			return new Runner();
		}
	}

	internal static readonly _003CRegexGenerator_g_003EFAEBA75AECD565C557FD0F7EEA5CC4C3570ECDC0E3B859FBB643DA469935D432F__MyRegex_0 Instance = new _003CRegexGenerator_g_003EFAEBA75AECD565C557FD0F7EEA5CC4C3570ECDC0E3B859FBB643DA469935D432F__MyRegex_0();

	private _003CRegexGenerator_g_003EFAEBA75AECD565C557FD0F7EEA5CC4C3570ECDC0E3B859FBB643DA469935D432F__MyRegex_0()
	{
		pattern = "[^a-zA-Z0-9]";
		roptions = RegexOptions.None;
		Regex.ValidateMatchTimeout(_003CRegexGenerator_g_003EFAEBA75AECD565C557FD0F7EEA5CC4C3570ECDC0E3B859FBB643DA469935D432F__Utilities.s_defaultTimeout);
		internalMatchTimeout = _003CRegexGenerator_g_003EFAEBA75AECD565C557FD0F7EEA5CC4C3570ECDC0E3B859FBB643DA469935D432F__Utilities.s_defaultTimeout;
		factory = new RunnerFactory();
		capsize = 1;
	}
}
