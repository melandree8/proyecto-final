package org.fleetio.platform.u202116018.shared.domain.model.exceptions;

/**
 * Unchecked exception thrown by the domain or application layers when a business rule is violated
 * while a transaction is in progress.
 *
 * <p>Being unchecked, it makes Spring roll back the surrounding local transaction when it propagates
 * out of the transactional operation. The shared {@code GlobalExceptionHandler} translates it into an
 * HTTP 409 (Conflict) response after the rollback has happened.</p>
 *
 * <p>The message is expected to be a message-bundle key (for example
 * {@code "business.vehicle.maintenance-not-required"}) so the error detail can be localized.</p>
 */
public class BusinessRuleViolationException extends RuntimeException {

    /**
     * Creates the exception.
     *
     * @param messageKey the message-bundle key (or plain text) describing the violated rule
     */
    public BusinessRuleViolationException(String messageKey) {
        super(messageKey);
    }
}
