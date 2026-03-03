package org.example;

import junit.framework.Test;
import junit.framework.TestCase;
import junit.framework.TestSuite;

/**
 * Unit test for the simple app.
 */
public class AppTest 
    extends TestCase
{
    /**
     * Create the test case.
     *
     * @param testName name of the test case
     */
    public AppTest( String testName )
    {
        // Forward the test name to the base JUnit 3 class.
        super( testName );
    }

    /**
     * @return the suite of tests being executed
     */
    public static Test suite()
    {
        // Build a JUnit 3 test suite for this class.
        return new TestSuite( AppTest.class );
    }

    /**
     * Basic sanity check for the test harness.
     */
    public void testSanity()
    {
        assertTrue( true );
    }
}
