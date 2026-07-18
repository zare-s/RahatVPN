package com.v2ray.ang.smartconnect

/**
 * Current Smart Connect workflow state.
 */
enum class SmartConnectState {

    /**
     * Nothing is running.
     */
    IDLE,

    /**
     * Updating subscriptions.
     */
    UPDATING,

    /**
     * Measuring all servers.
     */
    TESTING,

    /**
     * Sorting servers by delay.
     */
    SORTING,

    /**
     * Selecting best server.
     */
    SELECTING,

    /**
     * Starting VPN service.
     */
    CONNECTING,

    /**
     * Connected successfully.
     */
    CONNECTED,

    /**
     * Workflow failed.
     */
    ERROR
}