import {afterEach, describe, expect, test, vi} from 'vitest';
import {ApiHandler} from './api';

describe('ApiHandler', () => {
	const originalFetch = globalThis.fetch;

	afterEach(() => {
		globalThis.fetch = originalFetch;
	});

	test('calls the default fetch with the global object as its receiver', async () => {
		const fetchSpy = vi.fn(function (this: unknown) {
			// Browsers require fetch to be called on the global object
			// (e.g. window), otherwise they throw a TypeError.
			if (this !== globalThis) {
				throw new TypeError(
					"'fetch' called on an object that does not implement interface Window."
				);
			}

			return Promise.resolve(new Response('{}'));
		});
		globalThis.fetch = fetchSpy as typeof fetch;

		const api = new ApiHandler();
		await expect(
			api.compileMindcode({ sourceId: null, source: '', target: '', run: false })
		).resolves.toEqual({});

		expect(fetchSpy).toHaveBeenCalledOnce();
	});
});
