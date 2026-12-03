package io.element.android.features.messages.impl.timeline.groups

import com.google.common.truth.Truth.assertThat
import io.element.android.features.messages.impl.timeline.model.TimelineItem
import io.element.android.features.messages.impl.timeline.model.event.GroupableStateEvent
import io.element.android.features.messages.impl.timeline.model.event.TimelineItemStateEventContent
import io.element.android.features.messages.impl.timeline.factories.event.toGroupableStateEvent
import io.element.android.features.messages.impl.fixtures.aMessageEvent
import io.element.android.libraries.matrix.api.timeline.item.event.OtherState
import org.junit.Test

/** Contract tests for the four typed Matrix state events allowed in collapsed groups. */
class SelectiveStateEventGroupingTest {
    private val grouper = TimelineItemGrouper()

    @Test
    fun `T01 only the four typed Matrix states receive a grouping category`() {
        assertThat(OtherState.RoomCreate.toGroupableStateEvent()).isEqualTo(GroupableStateEvent.RoomCreate)
        assertThat(OtherState.RoomName(null).toGroupableStateEvent()).isEqualTo(GroupableStateEvent.RoomName)
        assertThat(OtherState.RoomTopic(null).toGroupableStateEvent()).isEqualTo(GroupableStateEvent.RoomTopic)
        assertThat(OtherState.RoomAvatar(null).toGroupableStateEvent()).isEqualTo(GroupableStateEvent.RoomAvatar)
        assertThat(OtherState.RoomEncryption.toGroupableStateEvent()).isNull()
    }

    @Test
    fun `T02 one targeted event is a collapsed and expandable group`() {
        val event = aStateEvent(GroupableStateEvent.RoomCreate)
        val result = grouper.group(listOf(event))
        assertThat(result.single()).isInstanceOf(TimelineItem.GroupedEvents::class.java)
        assertThat((result.single() as TimelineItem.GroupedEvents).events).containsExactly(event)
    }

    @Test
    fun `T03 consecutive targeted events form one chronological group`() {
        val first = aStateEvent(GroupableStateEvent.RoomName, "first")
        val second = aStateEvent(GroupableStateEvent.RoomTopic, "second")
        val result = grouper.group(listOf(second, first)).single() as TimelineItem.GroupedEvents
        assertThat(result.events).containsExactly(first, second).inOrder()
    }

    @Test
    fun `T04 a message separates two targeted groups`() {
        val first = aStateEvent(GroupableStateEvent.RoomName, "first")
        val second = aStateEvent(GroupableStateEvent.RoomAvatar, "second")
        val result = grouper.group(listOf(second, aMessageEvent(), first))
        assertThat(result).hasSize(3)
        assertThat(result[0]).isInstanceOf(TimelineItem.GroupedEvents::class.java)
        assertThat(result[1]).isInstanceOf(TimelineItem.Event::class.java)
        assertThat(result[2]).isInstanceOf(TimelineItem.GroupedEvents::class.java)
    }

    @Test
    fun `T05 non targeted security state is not collapsed`() {
        val event = aMessageEvent().copy(content = TimelineItemStateEventContent("encryption", null))
        assertThat(grouper.group(listOf(event))).containsExactly(event)
    }

    private fun aStateEvent(category: GroupableStateEvent, body: String = category.name): TimelineItem.Event =
        aStateEventFactory(category, body)
}

private fun aStateEventFactory(category: GroupableStateEvent, body: String): TimelineItem.Event {
    val base = aMessageEvent()
    return base.copy(content = TimelineItemStateEventContent(body, category))
}
