package com.example.designpatternhelloworld.bridgepatter;

import com.example.designpatterhelloworld.bridgepattern.EmailSender;
import com.example.designpatterhelloworld.bridgepattern.NormalMessage;
import com.example.designpatterhelloworld.bridgepattern.SMSSender;
import com.example.designpatterhelloworld.bridgepattern.UrgentMessage;
import org.junit.jupiter.api.Test;

public class TestBridgePattern {
    @Test
    public void testBridgePattern() {
        NormalMessage normalMessageWithSMS = new NormalMessage(new SMSSender());
        normalMessageWithSMS.send("Nice to meet you!");

        NormalMessage normalMessageWithEmail = new NormalMessage(new EmailSender());
        normalMessageWithEmail.send("<img alt='a beautiful image' src='https://image.example.com'/>");

        UrgentMessage urgentMessageWithSMS = new UrgentMessage(new SMSSender());
        urgentMessageWithSMS.send("I was trapped in a room! I need you help.");

        UrgentMessage urgentMessageWithEmail = new UrgentMessage(new EmailSender());
        urgentMessageWithEmail.send("I have lots of work to do! I need you help.");
    }
}
