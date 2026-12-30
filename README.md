# Build Timestamp Plugin

Adding `BUILD_TIMESTAMP` to Jenkins env vars,

## Daylight Saving Time

DST is not enabled by default.
If your location uses DST, you can enable it by setting the `timezone`
to the correct `city` such as `America/New_York`.
Set the timezone to corresponding city, such as `America/New_York` to display Daylight Saving Time format when Daylight Saving Time is enabled.

## More vars and formats

If a script expects the old `BUILD_ID` format, open **Manage Jenkins → System → Build Timestamp**.
Under **Export more variables**, click **Add**.

- Set **Name** to `BUILD_CREATED_TIMESTAMP`.
- Set **Pattern** to `yyyy-MM-dd_HH-mm-ss`.
- Set **Shift timestamp** to `- 0 days 0 hours 0 minutes`.

Save the configuration and use `BUILD_CREATED_TIMESTAMP` in your script.
It gives you the current build's timestamp in the plugin's time zone without changing `BUILD_ID`.

## Optional date/time shift

For additional variables you can define shift (days, hours, minutes) which will be added to build timestamp.
This allows to run build plan with previous day specified as parameter.

Export build timestamps to build env variables.

# Configure

`BUILD_TIMESTAMP` exported by default, and you can add more variables
with different format patterns in Global Configure page.  
![](docs/images/global-config.png)

# Using timestamps in Maven/Gradle/Shell

They are available in Maven build and Gradle build as built-in
properties/variables as well.

Maven:  
As defined property in pom, equals to

```
System.getProperty('BUILD_TIMESTAMP')
```

Gradle:

```
System.getenv('BUILD_TIMESTAMP')
```

Shell:

```
"$BUILD_TIMESTAMP"
```

## Contributing

Refer to our [contribution guidelines](https://github.com/jenkinsci/.github/blob/master/CONTRIBUTING.md).

## LICENSE

Licensed under MIT, see [LICENSE](LICENSE.md).
