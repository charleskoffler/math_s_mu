package org.clprolf.smu.entities;

/**
 * Additive projection arc: multiple = root * coFactor.
 */
public record GenerativeLink(int n, int root, int coFactor) {}