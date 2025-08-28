// Paths (use double backslashes or forward slashes to avoid escape issues)
String jmeterPath = "C:\\Users\\yosry\\Downloads\\apache-jmeter-5.6.3\\apache-jmeter-5.6.3\\bin\\jmeter.bat"
String testPlan = "C:\\Users\\yosry\\Downloads\\apache-jmeter-5.6.3\\apache-jmeter-5.6.3\\bin\\HTTP Header Manager.jmx"

// Build command to run JMeter in non-GUI mode (-n) and specify test plan (-t)
String command = "\"${jmeterPath}\" -n -t \"${testPlan}\" -l result.jtl"

// Execute the command
Process process = command.execute()

// Wait for the JMeter test to finish
int exitCode = process.waitFor()

println "JMeter test finished with exit code: ${exitCode}"

// Optionally, you can read the console output from JMeter and print it
def outputStream = new StringBuffer()
def errorStream = new StringBuffer()

process.consumeProcessOutput(outputStream, errorStream)

println "JMeter output:\n" + outputStream.toString()
if(errorStream) {
    println "JMeter errors:\n" + errorStream.toString()
}

// Fail Katalon test if JMeter execution failed
if (exitCode != 0) {
    com.kms.katalon.core.util.KeywordUtil.markFailed("JMeter test failed with exit code: ${exitCode}")
}
